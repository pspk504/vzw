package com.vzw.Product_Catalog_Service.constants;

public final class ApiPaths {

    private ApiPaths() {}

    public static final String API_V1_BASE = "/api/v1";

    public static final String PRODUCTS_PUBLIC = API_V1_BASE + "/products";
    public static final String PRODUCTS_ADMIN  = API_V1_BASE + "/admin/products";
    public static final String CATEGORIES      = API_V1_BASE + "/categories";
}
