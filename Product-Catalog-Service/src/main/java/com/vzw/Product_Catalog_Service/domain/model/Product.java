package com.vzw.Product_Catalog_Service.domain.model;


import com.vzw.Product_Catalog_Service.enums.ProductStatus;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "products",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_product_slug", columnNames = "slug")
        })
public class Product extends BaseEntity {

    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false, length = 180)
    private String slug;

    @Column(length = 100)
    private String brand;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id",
            foreignKey = @ForeignKey(name = "fk_product_category"))
    private Category category;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ProductStatus status = ProductStatus.DRAFT;

    @Column(columnDefinition = "text")
    private String description;

    // getters/setters
}

