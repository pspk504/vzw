package com.vzw.cart_service.integration.catalog;

import com.vzw.cart_service.exception.BusinessException;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CatalogClient {

    private final RestClient restClient;

    // Base URL of Catalog Service
    private static final String CATALOG_BASE_URL = "http://localhost:8080";

    public CatalogClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public CatalogProductDto getProductBySku(String sku) {
        try {
            return restClient.get()
                    // ✅ FIXED PATH
                    .uri(CATALOG_BASE_URL + "/api/v1/catalog/sku/{sku}", sku)
                    .retrieve()
                    .body(CatalogProductDto.class);
        } catch (Exception ex) {
            throw new BusinessException("Product not found for SKU: " + sku);
        }
    }
}
