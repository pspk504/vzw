package com.vzw.Product_Catalog_Service.domain.model;


import com.vzw.Product_Catalog_Service.enums.CurrencyCode;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Data
@Table(name = "product_variants",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_variant_sku", columnNames = "sku")
        })
public class ProductVariant extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id",
            foreignKey = @ForeignKey(name = "fk_variant_product"))
    private Product product;

    @Column(nullable = false, length = 64)
    private String sku;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Column(precision = 12, scale = 2)
    private BigDecimal discountPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private CurrencyCode currency = CurrencyCode.INR;

    @Column(length = 50)
    private String color;

    @Column(length = 50)
    private String size;

    // getters/setters
}

