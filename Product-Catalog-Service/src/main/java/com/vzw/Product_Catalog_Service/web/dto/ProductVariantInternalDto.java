package com.vzw.Product_Catalog_Service.web.dto;

import lombok.Data;

@Data
public class ProductVariantInternalDto {

    private Long variantId;
    private String sku;
    private Long productId;
    private String productStatus;

    public ProductVariantInternalDto(Long variantId,
                                     String sku,
                                     Long productId,
                                     String productStatus) {
        this.variantId = variantId;
        this.sku = sku;
        this.productId = productId;
        this.productStatus = productStatus;
    }

    public Long getVariantId() { return variantId; }
    public String getSku() { return sku; }
    public Long getProductId() { return productId; }
    public String getProductStatus() { return productStatus; }
}

