package com.vzw.Product_Catalog_Service.web.controller;

import com.vzw.Product_Catalog_Service.service.ProductVariantService;
import com.vzw.Product_Catalog_Service.web.dto.CatalogProductDto;
import com.vzw.Product_Catalog_Service.web.dto.ProductVariantDto;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ProductVariantController {

    private final ProductVariantService variantService;

    public ProductVariantController(ProductVariantService variantService) {
        this.variantService = variantService;
    }

    // CREATE for a specific product
    @PostMapping("/admin/products/{productId}/variants")
    public ResponseEntity<ProductVariantDto> createVariant(
            @PathVariable Long productId,
            @Valid @RequestBody ProductVariantDto request) {
        ProductVariantDto created = variantService.createVariant(productId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // READ one variant
    @GetMapping("/variants/{id}")
    public ResponseEntity<ProductVariantDto> getVariant(@PathVariable Long id) {
        return ResponseEntity.ok(variantService.getVariant(id));
    }

    // READ all variants for a product
    @GetMapping("/products/{productId}/variants")
    public ResponseEntity<List<ProductVariantDto>> getVariantsForProduct(@PathVariable Long productId) {
        return ResponseEntity.ok(variantService.getVariantsForProduct(productId));
    }

    // UPDATE
    @PutMapping("/admin/variants/{id}")
    public ResponseEntity<ProductVariantDto> updateVariant(
            @PathVariable Long id,
            @Valid @RequestBody ProductVariantDto request) {
        ProductVariantDto updated = variantService.updateVariant(id, request);
        return ResponseEntity.ok(updated);
    }

    // DELETE
    @DeleteMapping("/admin/variants/{id}")
    public ResponseEntity<Void> deleteVariant(@PathVariable Long id) {
        variantService.deleteVariant(id);
        return ResponseEntity.noContent().build();
    }



}

