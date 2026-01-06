package com.vzw.Product_Catalog_Service.service;


import com.vzw.Product_Catalog_Service.web.dto.ProductVariantDto;

import java.util.List;

public interface ProductVariantService {

    ProductVariantDto createVariant(Long productId, ProductVariantDto request);

    ProductVariantDto updateVariant(Long variantId, ProductVariantDto request);

    ProductVariantDto getVariant(Long variantId);

    List<ProductVariantDto> getVariantsForProduct(Long productId);

    void deleteVariant(Long variantId);
}

