package com.vzw.Product_Catalog_Service.service.impls;

import com.vzw.Product_Catalog_Service.constants.Messages;
import com.vzw.Product_Catalog_Service.domain.model.*;
import com.vzw.Product_Catalog_Service.domain.repository.*;
import com.vzw.Product_Catalog_Service.web.dto.PageResponse;
import com.vzw.Product_Catalog_Service.enums.ProductStatus;
import com.vzw.Product_Catalog_Service.exception.BusinessException;
import com.vzw.Product_Catalog_Service.exception.NotFoundException;
import com.vzw.Product_Catalog_Service.service.ProductBusinessValidator;
import com.vzw.Product_Catalog_Service.service.ProductService;
import com.vzw.Product_Catalog_Service.web.dto.*;
import com.vzw.Product_Catalog_Service.web.mapper.ProductMapper;

import org.springframework.cache.annotation.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
@CacheConfig(cacheNames = "products")
public class ProductServiceImpl implements ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductServiceImpl.class);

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

    // ---------------------------------------------------------
    // CREATE PRODUCT
    // ---------------------------------------------------------

    @Override
    @CacheEvict(value = {"products", "product_search"}, allEntries = true)
    public ProductResponse createProduct(ProductCreateRequest request) {

        log.info("Creating new product with slug {}", request.getSlug());

        Category category = getCategoryOrThrow(request.getCategoryId());

        if (productRepository.existsBySlug(request.getSlug())) {
            throw new BusinessException("Product slug already exists: " + request.getSlug());
        }

        request.getVariants().forEach(ProductBusinessValidator::validateVariant);

        Product product = productMapper.toEntity(request, category);
        product = productRepository.save(product);

        final Product savedProduct = product;

        List<ProductVariant> variants = request.getVariants().stream()
                .map(dto -> {
                    if (variantRepository.existsBySku(dto.getSku())) {
                        throw new BusinessException(String.format(Messages.SKU_ALREADY_EXISTS, dto.getSku()));
                    }
                    return productMapper.toVariantEntity(dto, savedProduct);
                })
                .collect(Collectors.toList());

        variants = variantRepository.saveAll(variants);

        List<ProductImage> images = Collections.emptyList();

        if (request.getImages() != null && !request.getImages().isEmpty()) {

            images = request.getImages().stream()
                    .map(dto -> productMapper.toImageEntity(dto, savedProduct))
                    .collect(Collectors.toList());

            images = imageRepository.saveAll(images);
        }

        return productMapper.toResponse(savedProduct, variants, images, category);
    }

    // ---------------------------------------------------------
    // UPDATE PRODUCT
    // ---------------------------------------------------------

    @Override
    @Caching(
            put = {
                    @CachePut(key = "#productId")
            },
            evict = {
                    @CacheEvict(value = "product_search", allEntries = true)
            }
    )
    public ProductResponse updateProduct(Long productId, ProductUpdateRequest request) {

        log.info("Updating product with id {}", productId);

        Product product = getProductOrThrow(productId);
        Category category = getCategoryOrThrow(request.getCategoryId());

        productMapper.updateEntity(request, product, category);
        product = productRepository.save(product);

        List<ProductVariant> variants = variantRepository.findByProductId(productId);
        List<ProductImage> images = imageRepository.findByProductIdOrderBySortOrderAsc(productId);

        return productMapper.toResponse(product, variants, images, category);
    }

    // ---------------------------------------------------------
    // GET PRODUCT BY ID
    // ---------------------------------------------------------

    @Override
    @Cacheable(key = "#id")
    @Transactional(readOnly = true)
    public ProductResponse getById(Long id) {

        log.info("Fetching product from DATABASE for id {}", id);

        Product product = getProductOrThrow(id);

        List<ProductVariant> variants = variantRepository.findByProductId(id);
        List<ProductImage> images = imageRepository.findByProductIdOrderBySortOrderAsc(id);

        return productMapper.toResponse(product, variants, images, product.getCategory());
    }

    // ---------------------------------------------------------
    // SEARCH PRODUCTS
    // ---------------------------------------------------------

    @Override
    @Cacheable(value = "product_search",
            key = "#categoryId + '-' + #text + '-' + #pageable.pageNumber")
    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> searchProducts(Long categoryId,
                                                        String text,
                                                        Pageable pageable) {

        log.info("Fetching products from DATABASE for search");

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

    // ---------------------------------------------------------
    // DELETE PRODUCT
    // ---------------------------------------------------------

    @Override
    @CacheEvict(value = {"products", "product_search"}, allEntries = true)
    public void deleteProduct(Long id) {

        log.info("Deleting product with id {}", id);

        Product product = getProductOrThrow(id);

        product.setStatus(ProductStatus.INACTIVE);

        productRepository.save(product);
    }

    // ---------------------------------------------------------
    // HELPERS
    // ---------------------------------------------------------

    private Product getProductOrThrow(Long productId) {

        return productRepository.findById(productId)
                .orElseThrow(() ->
                        new NotFoundException(
                                String.format(Messages.PRODUCT_NOT_FOUND, productId)));
    }

    private Category getCategoryOrThrow(Long categoryId) {

        return categoryRepository.findById(categoryId)
                .orElseThrow(() ->
                        new NotFoundException(
                                String.format(Messages.CATEGORY_NOT_FOUND, categoryId)));
    }
}