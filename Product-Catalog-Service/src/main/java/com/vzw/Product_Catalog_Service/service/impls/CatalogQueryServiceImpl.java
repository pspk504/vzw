package com.vzw.Product_Catalog_Service.service.impls;


import com.vzw.Product_Catalog_Service.domain.model.ProductVariant;
import com.vzw.Product_Catalog_Service.domain.repository.ProductVariantRepository;
import com.vzw.Product_Catalog_Service.exception.BusinessException;
import com.vzw.Product_Catalog_Service.service.CatalogQueryService;
import com.vzw.Product_Catalog_Service.web.dto.CatalogProductDto;
import org.springframework.stereotype.Service;

@Service
public class CatalogQueryServiceImpl implements CatalogQueryService {

    private final ProductVariantRepository variantRepo;

    public CatalogQueryServiceImpl(ProductVariantRepository variantRepo) {
        this.variantRepo = variantRepo;
    }

    @Override
    public CatalogProductDto getBySku(String sku) {

        ProductVariant variant = variantRepo.findBySku(sku)
                .orElseThrow(() ->
                        new BusinessException(
                                "Product not found for SKU: " + sku));

        return new CatalogProductDto(
                variant.getSku(),
                variant.getProduct().getName(),
                variant.getPrice()
        );
    }
}

