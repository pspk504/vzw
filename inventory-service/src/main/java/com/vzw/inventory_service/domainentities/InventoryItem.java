package com.vzw.inventory_service.domainentities;





import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Data
@Table(
        name = "inventory_item",
        uniqueConstraints = @UniqueConstraint(columnNames = "sku")
)
@Getter
@Setter
public class InventoryItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 64)
    private String sku;

    @Column(nullable = false)
    private Long productId;

    @Column(nullable = false)
    private Long quantity = 0L;

    @Column(nullable = false)
    private Long reserved = 0L;

    @Version
    private Long version;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    @PrePersist
    protected void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = Instant.now();
    }

    @Transient
    public long getAvailable() {
        return Math.max(quantity - reserved, 0L);
    }
}
