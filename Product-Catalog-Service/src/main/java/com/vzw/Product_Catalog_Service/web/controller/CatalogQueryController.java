package com.vzw.Product_Catalog_Service.web.controller;


import com.vzw.Product_Catalog_Service.service.CatalogQueryService;
import com.vzw.Product_Catalog_Service.web.dto.CatalogProductDto;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/catalog")
public class CatalogQueryController {

    private final CatalogQueryService service;

    public CatalogQueryController(CatalogQueryService service) {
        this.service = service;
    }

    @GetMapping("/sku/{sku}")
    public CatalogProductDto getBySku(@PathVariable String sku) {
        return service.getBySku(sku);
    }
}

