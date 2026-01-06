package com.vzw.inventory_service.integration.catalog;


import com.vzw.inventory_service.exception.BusinessException;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CatalogClient {

    private final RestClient restClient;

    public CatalogClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public CatalogVariantDto validateSku(String sku) {
        try {
            return restClient.get()
                    .uri("/api/v1/internal/variants/sku/{sku}", sku)
                    .retrieve()
                    .body(CatalogVariantDto.class);
        } catch (Exception ex) {
            throw new BusinessException("Invalid SKU or Catalog service unavailable: " + sku);
        }
    }
}

