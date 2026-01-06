package com.vzw.Product_Catalog_Service.domain.repository;

import com.vzw.Product_Catalog_Service.domain.model.ProductVariant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductVariantRepository extends JpaRepository<ProductVariant, Long> {

    boolean existsBySku(String sku);


    List<ProductVariant> findByProductId(Long productId);

    void deleteByIdIn(List<Long> ids);
    Optional<ProductVariant> findBySku(String sku);


    //boolean existsBySku(String sku);

}
