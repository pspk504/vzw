package com.vzw.inventory_service.service;


import com.vzw.inventory_service.web.dto.InventoryDto;

public interface InventoryService {

    InventoryDto adjustStock(String sku, Long quantityDelta);

    boolean reserve(String txId, String sku, Long quantity);

    boolean commit(String txId, String sku, Long quantity);

    boolean release(String txId, String sku, Long quantity);

    InventoryDto getBySku(String sku);
}

