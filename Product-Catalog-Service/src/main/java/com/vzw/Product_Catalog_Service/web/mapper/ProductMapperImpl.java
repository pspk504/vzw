package com.vzw.Product_Catalog_Service.web.mapper;





import com.vzw.Product_Catalog_Service.domain.model.Category;
import com.vzw.Product_Catalog_Service.domain.model.Product;
import com.vzw.Product_Catalog_Service.domain.model.ProductImage;
import com.vzw.Product_Catalog_Service.domain.model.ProductVariant;
import com.vzw.Product_Catalog_Service.web.dto.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public Product toEntity(ProductCreateRequest request, Category category) {
        Product product = new Product();
        product.setName(request.getName());
        product.setSlug(request.getSlug());
        product.setBrand(request.getBrand());
        product.setCategory(category);
        product.setStatus(request.getStatus());
        product.setDescription(request.getDescription());
        return product;
    }

    @Override
    public void updateEntity(ProductUpdateRequest request, Product product, Category category) {
        product.setName(request.getName());
        product.setSlug(request.getSlug());
        product.setBrand(request.getBrand());
        product.setCategory(category);
        product.setStatus(request.getStatus());
        product.setDescription(request.getDescription());
    }

    @Override
    public ProductResponse toResponse(Product product,
                                      List<ProductVariant> variants,
                                      List<ProductImage> images,
                                      Category category) {

        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setSlug(product.getSlug());
        response.setBrand(product.getBrand());
        response.setStatus(product.getStatus());
        response.setDescription(product.getDescription());
        response.setCreatedAt(product.getCreatedAt());
        response.setUpdatedAt(product.getUpdatedAt());

        // Category
        if (category != null) {
            Long parentId = category.getParent() != null ? category.getParent().getId() : null;
            CategoryDto categoryDto = new CategoryDto(
                    category.getId(),
                    category.getName(),
                    category.getSlug(),
                    parentId,
                    category.isActive()
            );
            response.setCategory(categoryDto);
        }

        // Variants
        if (variants != null) {
            List<ProductVariantDto> variantDtos = variants.stream()
                    .map(this::toVariantDto)
                    .collect(Collectors.toList());
            response.setVariants(variantDtos);
        }

        // Images
        if (images != null) {
            List<ProductImageDto> imageDtos = images.stream()
                    .map(this::toImageDto)
                    .collect(Collectors.toList());
            response.setImages(imageDtos);
        }

        return response;
    }

    @Override
    public ProductVariant toVariantEntity(ProductVariantDto dto, Product product) {
        ProductVariant variant = new ProductVariant();
        variant.setId(dto.getId()); // null for new variants
        variant.setProduct(product);
        variant.setSku(dto.getSku());
        variant.setPrice(dto.getPrice());
        variant.setDiscountPrice(dto.getDiscountPrice());
        variant.setCurrency(dto.getCurrency());
        variant.setColor(dto.getColor());
        variant.setSize(dto.getSize());
        return variant;
    }

    @Override
    public ProductImage toImageEntity(ProductImageDto dto, Product product) {
        ProductImage image = new ProductImage();
        //image.setId(dto.getId()); // null for new images
        image.setProduct(product);
        image.setUrl(dto.getUrl());
        image.setPrimaryImage(dto.isPrimaryImage());
        image.setSortOrder(dto.getSortOrder());
        return image;
    }

    // Helpers

    private ProductVariantDto toVariantDto(ProductVariant variant) {
        ProductVariantDto dto = new ProductVariantDto();
        dto.setId(variant.getId());
        dto.setSku(variant.getSku());
        dto.setPrice(variant.getPrice());
        dto.setDiscountPrice(variant.getDiscountPrice());
        dto.setCurrency(variant.getCurrency());
        dto.setColor(variant.getColor());
        dto.setSize(variant.getSize());
        return dto;
    }

    private ProductImageDto toImageDto(ProductImage image) {
        ProductImageDto dto = new ProductImageDto();
       // dto.setId(image.getId());
        dto.setUrl(image.getUrl());
        dto.setPrimaryImage(image.isPrimaryImage());
        dto.setSortOrder(image.getSortOrder());
        return dto;
    }
}
