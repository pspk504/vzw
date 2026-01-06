package com.vzw.Product_Catalog_Service.domain.repository;



import com.vzw.Product_Catalog_Service.domain.model.Product;
import com.vzw.Product_Catalog_Service.enums.ProductStatus;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsBySlug(String slug);

    Page<Product> findByStatus(ProductStatus status, Pageable pageable);

    Page<Product> findByCategoryIdAndStatus(Long categoryId,
                                            ProductStatus status,
                                            Pageable pageable);

    Page<Product> findByNameContainingIgnoreCaseAndStatus(String name,
                                                          ProductStatus status,
                                                          Pageable pageable);
}
