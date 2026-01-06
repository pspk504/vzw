package com.vzw.inventory_service.repository;


import com.vzw.inventory_service.domainentities.InventoryTransaction;
import com.vzw.inventory_service.enumpack.InventoryOperation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface InventoryTransactionRepository extends JpaRepository<InventoryTransaction, Long> {
    Optional<InventoryTransaction> findByTxIdAndOperation(String txId, String operation);
    boolean existsByTxIdAndOperation(String txId, InventoryOperation operation);
}
