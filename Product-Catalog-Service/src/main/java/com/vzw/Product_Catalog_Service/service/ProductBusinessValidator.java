package com.vzw.Product_Catalog_Service.service;


import com.vzw.Product_Catalog_Service.exception.BusinessException;
import com.vzw.Product_Catalog_Service.web.dto.ProductVariantDto;

public final class ProductBusinessValidator {

    private ProductBusinessValidator() {}

    public static void validateVariant(ProductVariantDto dto) {
        if (dto.getDiscountPrice() != null &&
                dto.getDiscountPrice().compareTo(dto.getPrice()) > 0) {
            throw new BusinessException(
                    "Discount price cannot be greater than base price for SKU: " + dto.getSku()
            );
        }
    }
}

