package com.vzw.Product_Catalog_Service.web.dto;



import com.vzw.Product_Catalog_Service.enums.ProductStatus;
import lombok.Data;

import java.time.Instant;
import java.util.List;
@Data
public class ProductResponse {

    private Long id;
    private String name;
    private String slug;
    private String brand;
    private ProductStatus status;
    private String description;
    private CategoryDto category;
    private List<ProductVariantDto> variants;
    private List<ProductImageDto> images;
    private Instant createdAt;
    private Instant updatedAt;

    // getters/setters
}

