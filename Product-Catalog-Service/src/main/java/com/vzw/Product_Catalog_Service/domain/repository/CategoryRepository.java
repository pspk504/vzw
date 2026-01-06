package com.vzw.Product_Catalog_Service.domain.repository;



import com.vzw.Product_Catalog_Service.domain.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    boolean existsBySlug(String slug);

    Optional<Category> findBySlug(String slug);
}

