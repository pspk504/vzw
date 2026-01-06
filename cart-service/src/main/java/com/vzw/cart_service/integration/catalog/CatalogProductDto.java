package com.vzw.cart_service.integration.catalog;



import java.math.BigDecimal;

public class CatalogProductDto {

    private String sku;
    private String name;
    private BigDecimal price;

    public String getSku() { return sku; }
    public String getName() { return name; }
    public BigDecimal getPrice() { return price; }
}

