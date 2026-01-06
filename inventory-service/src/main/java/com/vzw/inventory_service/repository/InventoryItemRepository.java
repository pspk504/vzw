package com.vzw.inventory_service.repository;





import com.vzw.inventory_service.domainentities.InventoryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface InventoryItemRepository extends JpaRepository<InventoryItem, Long> {
    Optional<InventoryItem> findBySku(String sku);
    boolean existsBySku(String sku);
}

