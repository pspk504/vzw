package com.vzw.Product_Catalog_Service.domain.repository;



import com.vzw.Product_Catalog_Service.domain.model.Product;
import com.vzw.Product_Catalog_Service.domain.model.ProductImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductImageRepository extends JpaRepository<ProductImage, Long> {

    List<ProductImage> findByProduct(Product product);

    List<ProductImage> findByProductIdOrderBySortOrderAsc(Long productId);


    void deleteByIdIn(List<Long> ids);


    @Modifying
    @Query("update ProductImage pi set pi.primaryImage = false where pi.product.id = :productId")
    void resetPrimaryForProduct(@Param("productId") Long productId);
}

