package com.vzw.inventory_service.web.dto;



import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AdjustInventoryRequest {

    @NotBlank
    private String sku;

    private Long productId;

    @NotNull
    private Long quantityDelta; // positive to add, negative to remove

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    public Long getQuantityDelta() { return quantityDelta; }
    public void setQuantityDelta(Long quantityDelta) { this.quantityDelta = quantityDelta; }
}

