package com.vzw.order_service.integration.inventory;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class InventoryRequest {
    private String txId;
    private String sku;
    private Long quantity;
}

