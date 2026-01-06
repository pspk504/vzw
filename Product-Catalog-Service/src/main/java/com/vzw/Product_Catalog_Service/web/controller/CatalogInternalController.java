package com.vzw.Product_Catalog_Service.web.controller;





import com.vzw.Product_Catalog_Service.domain.model.ProductVariant;
import com.vzw.Product_Catalog_Service.domain.repository.ProductVariantRepository;
import com.vzw.Product_Catalog_Service.exception.NotFoundException;
import com.vzw.Product_Catalog_Service.web.dto.ProductVariantInternalDto;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/internal/variants")
public class CatalogInternalController {

    private final ProductVariantRepository variantRepository;

    public CatalogInternalController(ProductVariantRepository variantRepository) {
        this.variantRepository = variantRepository;
    }

    @GetMapping("/sku/{sku}")
    public ProductVariantInternalDto getVariantBySku(@PathVariable String sku) {

        ProductVariant variant = variantRepository.findBySku(sku)
                .orElseThrow(() ->
                        new NotFoundException("SKU not found: " + sku));

        return new ProductVariantInternalDto(
                variant.getId(),
                variant.getSku(),
                variant.getProduct().getId(),
                variant.getProduct().getStatus().name()
        );
    }
   /* @GetMapping("/api/v1/internal/variants/sku/{sku}")
    public ProductVariantInternalDto getVariantBySku1(@PathVariable String sku) {

        ProductVariant variant = variantRepository.findBySku(sku)
                .orElseThrow(() ->
                        new NotFoundException("SKU not found: " + sku));

        return new ProductVariantInternalDto(
                variant.getId(),
                variant.getSku(),
                variant.getProduct().getId(),
                variant.getProduct().getStatus().name()
        );
    }*/

}

