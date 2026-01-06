package com.vzw.Product_Catalog_Service.service.impls;

import com.vzw.Product_Catalog_Service.constants.Messages;
import com.vzw.Product_Catalog_Service.domain.model.Category;
import com.vzw.Product_Catalog_Service.domain.model.Product;
import com.vzw.Product_Catalog_Service.domain.model.ProductImage;
import com.vzw.Product_Catalog_Service.domain.model.ProductVariant;
import com.vzw.Product_Catalog_Service.domain.repository.CategoryRepository;
import com.vzw.Product_Catalog_Service.domain.repository.ProductImageRepository;
import com.vzw.Product_Catalog_Service.domain.repository.ProductRepository;
import com.vzw.Product_Catalog_Service.domain.repository.ProductVariantRepository;
import com.vzw.Product_Catalog_Service.web.dto.PageResponse; // <-- adjust package if different
import com.vzw.Product_Catalog_Service.enums.ProductStatus;
import com.vzw.Product_Catalog_Service.exception.BusinessException;
import com.vzw.Product_Catalog_Service.exception.NotFoundException;
import com.vzw.Product_Catalog_Service.service.ProductBusinessValidator;
import com.vzw.Product_Catalog_Service.service.ProductService;
import com.vzw.Product_Catalog_Service.web.dto.*;
import com.vzw.Product_Catalog_Service.web.mapper.ProductMapper;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductVariantRepository variantRepository;
    private final ProductImageRepository imageRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    public ProductServiceImpl(ProductRepository productRepository,
                              ProductVariantRepository variantRepository,
                              ProductImageRepository imageRepository,
                              CategoryRepository categoryRepository,
                              ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.variantRepository = variantRepository;
        this.imageRepository = imageRepository;
        this.categoryRepository = categoryRepository;
        this.productMapper = productMapper;
    }

    @Override
    public ProductResponse createProduct(ProductCreateRequest request) {
        Category category = getCategoryOrThrow(request.getCategoryId());

        if (productRepository.existsBySlug(request.getSlug())) {
            throw new BusinessException("Product slug already exists: " + request.getSlug());
        }

        // Business validation for variants
        request.getVariants().forEach(ProductBusinessValidator::validateVariant);

        Product product = productMapper.toEntity(request, category);
        product = productRepository.save(product);

        // IMPORTANT: make product effectively final for lambda
        final Product savedProduct = product;

        // Variants
        List<ProductVariant> variants = request.getVariants().stream()
                .map(dto -> {
                    if (variantRepository.existsBySku(dto.getSku())) {
                        throw new BusinessException(String.format(Messages.SKU_ALREADY_EXISTS, dto.getSku()));
                    }
                    return productMapper.toVariantEntity(dto, savedProduct);
                })
                .collect(Collectors.toList());
        variants = variantRepository.saveAll(variants);

        // Images
        List<ProductImage> images = Collections.emptyList();
        if (request.getImages() != null && !request.getImages().isEmpty()) {
            images = request.getImages().stream()
                    .map(dto -> productMapper.toImageEntity(dto, savedProduct))
                    .collect(Collectors.toList());
            images = imageRepository.saveAll(images);
        }

        return productMapper.toResponse(savedProduct, variants, images, category);
    }

    @Override
    public ProductResponse updateProduct(Long productId, ProductUpdateRequest request) {
        Product product = getProductOrThrow(productId);
        Category category = getCategoryOrThrow(request.getCategoryId());

        // Business validation for variants if present
        if (request.getVariants() != null) {
            request.getVariants().forEach(ProductBusinessValidator::validateVariant);
        }

        // Update product basic fields
        productMapper.updateEntity(request, product, category);
        product = productRepository.save(product);

        // --- Variants: add/update/delete ---
        List<ProductVariant> existingVariants = variantRepository.findByProductId(productId);
        Map<Long, ProductVariant> existingVariantMap = existingVariants.stream()
                .collect(Collectors.toMap(ProductVariant::getId, v -> v));

        List<Long> seenVariantIds = new ArrayList<>();
        List<ProductVariant> toSaveVariants = new ArrayList<>();

        if (request.getVariants() != null) {
            for (ProductVariantDto dto : request.getVariants()) {
                if (dto.getId() == null) {
                    // New variant
                    if (variantRepository.existsBySku(dto.getSku())) {
                        throw new BusinessException(String.format(Messages.SKU_ALREADY_EXISTS, dto.getSku()));
                    }
                    ProductVariant newVariant = productMapper.toVariantEntity(dto, product);
                    toSaveVariants.add(newVariant);
                } else {
                    // Update existing variant
                    ProductVariant existing = existingVariantMap.get(dto.getId());
                    if (existing == null) {
                        throw new BusinessException("Variant not found with id: " + dto.getId());
                    }
                    existing.setSku(dto.getSku());
                    existing.setPrice(dto.getPrice());
                    existing.setDiscountPrice(dto.getDiscountPrice());
                    existing.setCurrency(dto.getCurrency());
                    existing.setColor(dto.getColor());
                    existing.setSize(dto.getSize());
                    toSaveVariants.add(existing);
                    seenVariantIds.add(existing.getId());
                }
            }
        }

        // Variants to delete (not present in request anymore)
        List<Long> toDeleteVariantIds = existingVariants.stream()
                .map(ProductVariant::getId)
                .filter(id -> !seenVariantIds.contains(id))
                .collect(Collectors.toList());

        if (!toDeleteVariantIds.isEmpty()) {
            variantRepository.deleteByIdIn(toDeleteVariantIds);
        }

        List<ProductVariant> savedVariants = toSaveVariants.isEmpty()
                ? existingVariants
                : variantRepository.saveAll(toSaveVariants);

        // --- Images: add/update/delete ---
        List<ProductImage> existingImages = imageRepository.findByProductIdOrderBySortOrderAsc(productId);
        Map<Long, ProductImage> existingImageMap = existingImages.stream()
                .collect(Collectors.toMap(ProductImage::getId, img -> img));

        List<Long> seenImageIds = new ArrayList<>();
        List<ProductImage> toSaveImages = new ArrayList<>();

        if (request.getImages() != null) {
            for (ProductImageDto dto : request.getImages()) {
                if (dto.getId() == null) {
                    // New image
                    ProductImage newImage = productMapper.toImageEntity(dto, product);
                    toSaveImages.add(newImage);
                } else {
                    // Update existing image
                    ProductImage existing = existingImageMap.get(dto.getId());
                    if (existing == null) {
                        throw new BusinessException("Image not found with id: " + dto.getId());
                    }
                    existing.setUrl(dto.getUrl());
                    existing.setPrimaryImage(dto.isPrimaryImage());
                    existing.setSortOrder(dto.getSortOrder());
                    toSaveImages.add(existing);
                    seenImageIds.add(existing.getId());
                }
            }
        }

        List<Long> toDeleteImageIds = existingImages.stream()
                .map(ProductImage::getId)
                .filter(id -> !seenImageIds.contains(id))
                .collect(Collectors.toList());

        if (!toDeleteImageIds.isEmpty()) {
            imageRepository.deleteByIdIn(toDeleteImageIds);
        }

        List<ProductImage> savedImages = toSaveImages.isEmpty()
                ? existingImages
                : imageRepository.saveAll(toSaveImages);

        return productMapper.toResponse(product, savedVariants, savedImages, category);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getById(Long id) {
        Product product = getProductOrThrow(id);

        List<ProductVariant> variants = variantRepository.findByProductId(id);
        List<ProductImage> images = imageRepository.findByProductIdOrderBySortOrderAsc(id);
        Category category = product.getCategory();

        return productMapper.toResponse(product, variants, images, category);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> searchProducts(Long categoryId,
                                                        String text,
                                                        Pageable pageable) {

        Page<Product> products;
        if (text != null && !text.isBlank()) {
            products = productRepository.findByNameContainingIgnoreCaseAndStatus(
                    text, ProductStatus.ACTIVE, pageable);
        } else if (categoryId != null) {
            products = productRepository.findByCategoryIdAndStatus(
                    categoryId, ProductStatus.ACTIVE, pageable);
        } else {
            products = productRepository.findByStatus(ProductStatus.ACTIVE, pageable);
        }

        Page<ProductResponse> mapped = products.map(product -> {
            Long pid = product.getId();
            List<ProductVariant> variants = variantRepository.findByProductId(pid);
            List<ProductImage> images = imageRepository.findByProductIdOrderBySortOrderAsc(pid);
            return productMapper.toResponse(product, variants, images, product.getCategory());
        });

        return PageResponse.fromPage(mapped);
    }

    @Override
    public void deleteProduct(Long id) {
        Product product = getProductOrThrow(id);
        product.setStatus(ProductStatus.INACTIVE); // soft delete
        productRepository.save(product);
    }

    // Helpers

    private Product getProductOrThrow(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new NotFoundException(
                        String.format(Messages.PRODUCT_NOT_FOUND, productId)));
    }

    private Category getCategoryOrThrow(Long categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new NotFoundException(
                        String.format(Messages.CATEGORY_NOT_FOUND, categoryId)));
    }
}
