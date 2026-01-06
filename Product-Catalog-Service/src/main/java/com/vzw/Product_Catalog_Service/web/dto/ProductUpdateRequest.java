package com.vzw.Product_Catalog_Service.web.dto;


import com.vzw.Product_Catalog_Service.enums.ProductStatus;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.List;
@Data
public class ProductUpdateRequest {

    @NotBlank
    @Size(max = 150)
    private String name;

    @NotBlank
    @Size(max = 180)
    private String slug;

    @Size(max = 100)
    private String brand;

    @NotNull
    private Long categoryId;

    @Size(max = 5000)
    private String description;

    @NotNull
    private ProductStatus status;

    // Optional: allow updating variants & images too
    private List<ProductVariantDto> variants;

    private List<ProductImageDto> images;

    // getters/setters
}

