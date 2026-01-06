package com.vzw.Product_Catalog_Service.web.dto;



import java.math.BigDecimal;

public class CatalogProductDto {

    private String sku;
    private String name;
    private BigDecimal price;

    public CatalogProductDto() {
    }

    public CatalogProductDto(String sku, String name, BigDecimal price) {
        this.sku = sku;
        this.name = name;
        this.price = price;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }
}

