package com.vzw.Product_Catalog_Service.service;


import com.vzw.Product_Catalog_Service.web.dto.CatalogProductDto;

public interface CatalogQueryService {

    CatalogProductDto getBySku(String sku);
}

