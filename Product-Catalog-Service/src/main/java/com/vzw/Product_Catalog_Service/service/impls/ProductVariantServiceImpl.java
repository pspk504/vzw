package com.vzw.Product_Catalog_Service.service.impls;


import com.vzw.Product_Catalog_Service.constants.Messages;
import com.vzw.Product_Catalog_Service.domain.model.Product;
import com.vzw.Product_Catalog_Service.domain.model.ProductVariant;
import com.vzw.Product_Catalog_Service.domain.repository.ProductRepository;
import com.vzw.Product_Catalog_Service.domain.repository.ProductVariantRepository;
import com.vzw.Product_Catalog_Service.exception.BusinessException;
import com.vzw.Product_Catalog_Service.exception.NotFoundException;
import com.vzw.Product_Catalog_Service.service.ProductBusinessValidator;
import com.vzw.Product_Catalog_Service.service.ProductVariantService;
import com.vzw.Product_Catalog_Service.web.dto.CatalogProductDto;
import com.vzw.Product_Catalog_Service.web.dto.ProductVariantDto;
import com.vzw.Product_Catalog_Service.web.mapper.ProductMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProductVariantServiceImpl implements ProductVariantService {

    private final ProductVariantRepository variantRepository;
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductVariantServiceImpl(ProductVariantRepository variantRepository,
                                     ProductRepository productRepository,
                                     ProductMapper productMapper) {
        this.variantRepository = variantRepository;
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    @Override
    public ProductVariantDto createVariant(Long productId, ProductVariantDto request) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new NotFoundException(
                        String.format(Messages.PRODUCT_NOT_FOUND, productId)));

        ProductBusinessValidator.validateVariant(request);

        if (variantRepository.existsBySku(request.getSku())) {
            throw new BusinessException(String.format(Messages.SKU_ALREADY_EXISTS, request.getSku()));
        }

        ProductVariant variant = productMapper.toVariantEntity(request, product);
        variant = variantRepository.save(variant);
        return toDto(variant);
    }

    @Override
    public ProductVariantDto updateVariant(Long variantId, ProductVariantDto request) {
        ProductVariant variant = variantRepository.findById(variantId)
                .orElseThrow(() -> new NotFoundException("Variant not found with id: " + variantId));

        ProductBusinessValidator.validateVariant(request);

        // simple update
        variant.setSku(request.getSku());
        variant.setPrice(request.getPrice());
        variant.setDiscountPrice(request.getDiscountPrice());
        variant.setCurrency(request.getCurrency());
        variant.setColor(request.getColor());
        variant.setSize(request.getSize());

        variant = variantRepository.save(variant);
        return toDto(variant);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductVariantDto getVariant(Long variantId) {
        ProductVariant variant = variantRepository.findById(variantId)
                .orElseThrow(() -> new NotFoundException("Variant not found with id: " + variantId));
        return toDto(variant);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductVariantDto> getVariantsForProduct(Long productId) {
        List<ProductVariant> variants = variantRepository.findByProductId(productId);
        return variants.stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public void deleteVariant(Long variantId) {
        if (!variantRepository.existsById(variantId)) {
            throw new NotFoundException("Variant not found with id: " + variantId);
        }
        variantRepository.deleteById(variantId);
    }

    private ProductVariantDto toDto(ProductVariant variant) {
        ProductVariantDto dto = new ProductVariantDto();
        dto.setId(variant.getId());
        dto.setSku(variant.getSku());
        dto.setPrice(variant.getPrice());
        dto.setDiscountPrice(variant.getDiscountPrice());
        dto.setCurrency(variant.getCurrency());
        dto.setColor(variant.getColor());
        dto.setSize(variant.getSize());
        return dto;
    }



}

