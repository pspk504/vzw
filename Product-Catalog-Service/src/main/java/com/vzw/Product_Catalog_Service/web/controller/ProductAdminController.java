package com.vzw.Product_Catalog_Service.web.controller;


import com.vzw.Product_Catalog_Service.constants.ApiPaths;
import com.vzw.Product_Catalog_Service.service.ProductService;
import com.vzw.Product_Catalog_Service.web.dto.ProductCreateRequest;
import com.vzw.Product_Catalog_Service.web.dto.ProductResponse;
import com.vzw.Product_Catalog_Service.web.dto.ProductUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@Validated
@RequestMapping(ApiPaths.PRODUCTS_ADMIN)
public class ProductAdminController {

    private final ProductService productService;

    public ProductAdminController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(
            @Valid @RequestBody ProductCreateRequest request) {
        ProductResponse response = productService.createProduct(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductUpdateRequest request) {
        ProductResponse response = productService.updateProduct(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}

