package com.vzw.inventory_service.web.dto;



import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data

public class ReserveRequest {

    @NotBlank
    private String txId;

    @NotBlank
    private String sku;

    @NotNull
    @Min(1)
    private Long quantity;

    public String getTxId() { return txId; }
    public void setTxId(String txId) { this.txId = txId; }
    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public Long getQuantity() { return quantity; }
    public void setQuantity(Long quantity) { this.quantity = quantity; }
}
