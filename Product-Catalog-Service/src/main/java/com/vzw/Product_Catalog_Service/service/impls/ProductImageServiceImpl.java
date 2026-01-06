package com.vzw.Product_Catalog_Service.service.impls;

import com.vzw.Product_Catalog_Service.domain.model.Product;
import com.vzw.Product_Catalog_Service.domain.model.ProductImage;
import com.vzw.Product_Catalog_Service.domain.repository.ProductImageRepository;
import com.vzw.Product_Catalog_Service.domain.repository.ProductRepository;
import com.vzw.Product_Catalog_Service.exception.NotFoundException;
import com.vzw.Product_Catalog_Service.service.ImageStorageService;
import com.vzw.Product_Catalog_Service.service.ProductImageService;
import com.vzw.Product_Catalog_Service.web.dto.ProductImageDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@Transactional
public class ProductImageServiceImpl implements ProductImageService {

    private final ProductRepository productRepository;
    private final ProductImageRepository imageRepository;
    private final ImageStorageService imageStorageService;

    public ProductImageServiceImpl(ProductRepository productRepository,
                                   ProductImageRepository imageRepository,
                                   ImageStorageService imageStorageService) {
        this.productRepository = productRepository;
        this.imageRepository = imageRepository;
        this.imageStorageService = imageStorageService;
    }

    @Override
    public ProductImageDto uploadImage(Long productId, MultipartFile file, boolean primary, int sortOrder) {
        Product product = findProduct(productId);

        // 1) Store file (disk/cloud) and get URL
        String url = imageStorageService.storeProductImage(productId, file);

        // 2) Save metadata
        ProductImage image = new ProductImage();
        image.setProduct(product);
        image.setUrl(url);
        image.setPrimaryImage(primary);
        image.setSortOrder(sortOrder);

        if (primary) {
            imageRepository.resetPrimaryForProduct(productId);
        }

        image = imageRepository.save(image);
        return toDto(image);
    }

    @Override
    public ProductImageDto updateImageMeta(Long productId, Long imageId, ProductImageDto dto) {
        ProductImage image = findImageForProduct(productId, imageId);

        image.setUrl(dto.getUrl()); // usually unchanged; can be used if you move file
        image.setSortOrder(dto.getSortOrder());
        image.setPrimaryImage(dto.isPrimaryImage());

        if (dto.isPrimaryImage()) {
            imageRepository.resetPrimaryForProduct(productId);
            image.setPrimaryImage(true);
        }

        image = imageRepository.save(image);
        return toDto(image);
    }

    @Override
    public void deleteImage(Long productId, Long imageId) {
        ProductImage image = findImageForProduct(productId, imageId);

        // Optional: delete physical file too using url -> path
        // imageStorageService.deleteImageFile(image.getUrl()); // implement if needed

        imageRepository.delete(image);
    }

    @Override
    public void setPrimaryImage(Long productId, Long imageId) {
        ProductImage image = findImageForProduct(productId, imageId);

        imageRepository.resetPrimaryForProduct(productId);
        image.setPrimaryImage(true);
        imageRepository.save(image);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductImageDto getImage(Long imageId) {
        ProductImage image = imageRepository.findById(imageId)
                .orElseThrow(() -> new NotFoundException("Image not found with id: " + imageId));
        return toDto(image);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductImageDto> getImagesForProduct(Long productId) {
        List<ProductImage> images = imageRepository.findByProductIdOrderBySortOrderAsc(productId);
        return images.stream().map(this::toDto).toList();
    }

    // Helpers

    private Product findProduct(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new NotFoundException("Product not found with id: " + productId));
    }

    private ProductImage findImageForProduct(Long productId, Long imageId) {
        ProductImage image = imageRepository.findById(imageId)
                .orElseThrow(() -> new NotFoundException("Image not found with id: " + imageId));

        if (!image.getProduct().getId().equals(productId)) {
            throw new NotFoundException("Image " + imageId + " does not belong to product " + productId);
        }
        return image;
    }

    private ProductImageDto toDto(ProductImage image) {
        ProductImageDto dto = new ProductImageDto();
        dto.setId(image.getId());
        dto.setUrl(image.getUrl());
        dto.setPrimaryImage(image.isPrimaryImage());
        dto.setSortOrder(image.getSortOrder());
        return dto;
    }
}
