package com.vzw.Product_Catalog_Service.web.dto;


import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ProductImageDto {

    @NotBlank
    @Size(max = 500)
    private String url;
    private Long id;


    private boolean primaryImage;

    @Min(0)
    private int sortOrder;

    // getters/setters
}

