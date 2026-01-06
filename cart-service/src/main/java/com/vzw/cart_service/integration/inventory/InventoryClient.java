package com.vzw.cart_service.integration.inventory;


import com.vzw.cart_service.exception.BusinessException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class InventoryClient {

    private static final String INVENTORY_CB = "inventoryService";
    private static final String INVENTORY_BASE_URL = "http://localhost:8090";

    private final RestClient restClient;

    public InventoryClient(RestClient restClient) {
        this.restClient = restClient;
    }

    /**
     * Validate available stock for SKU
     */
    @CircuitBreaker(
            name = INVENTORY_CB,
            fallbackMethod = "inventoryFallback"
    )
    public void validateStock(String sku, int qty) {

        InventoryAvailabilityResponse response =
                restClient.get()
                        .uri(INVENTORY_BASE_URL + "/api/v1/inventory/{sku}", sku)
                        .retrieve()
                        .body(InventoryAvailabilityResponse.class);

        if (response == null || response.getAvailable() < qty) {
            throw new BusinessException(
                    "Insufficient stock for SKU: " + sku
            );
        }
    }

    /**
     * Circuit breaker fallback
     */
    public void inventoryFallback(String sku, int qty, Throwable ex) {
        throw new BusinessException(
                "Inventory service unavailable. Please try again later."
        );
    }
}
