package com.vzw.order_service.integration.inventory;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class InventoryClient {

    private final RestClient restClient;

    public InventoryClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public boolean reserve(String txId, String sku, Long qty) {
        InventoryResponse resp = restClient.post()
                .uri("/api/v1/inventory/reserve")
                .body(new InventoryRequest(txId, sku, qty))
                .retrieve()
                .body(InventoryResponse.class);
        return resp.isSuccess();
    }

    public void commit(String txId, String sku, Long qty) {
        restClient.post()
                .uri("/api/v1/inventory/commit")
                .body(new InventoryRequest(txId, sku, qty))
                .retrieve();
    }

    public void release(String txId, String sku, Long qty) {
        restClient.post()
                .uri("/api/v1/inventory/release")
                .body(new InventoryRequest(txId, sku, qty))
                .retrieve();
    }
}

