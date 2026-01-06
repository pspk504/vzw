package com.vzw.inventory_service.integration.catalog;


import lombok.Data;

@Data
public class CatalogVariantDto {

    private Long variantId;
    private String sku;
    private Long productId;
    private String productStatus;

    public Long getVariantId() { return variantId; }
    public void setVariantId(Long variantId) { this.variantId = variantId; }

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getProductStatus() { return productStatus; }
    public void setProductStatus(String productStatus) { this.productStatus = productStatus; }
}

