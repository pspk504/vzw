package com.vzw.Product_Catalog_Service.domain.model;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "product_images")
public class ProductImage extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id",
            foreignKey = @ForeignKey(name = "fk_image_product"))
    private Product product;

    @Column(nullable = false, length = 500)
    private String url;

    @Column(nullable = false)
    private boolean primaryImage = false;

    @Column(nullable = false)
    private int sortOrder = 0;

    // getters/setters
}

