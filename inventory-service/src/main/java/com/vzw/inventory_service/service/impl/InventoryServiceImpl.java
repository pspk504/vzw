package com.vzw.inventory_service.service.impl;



import com.vzw.inventory_service.domainentities.InventoryItem;
import com.vzw.inventory_service.domainentities.InventoryTransaction;
import com.vzw.inventory_service.enumpack.InventoryOperation;
import com.vzw.inventory_service.enumpack.InventoryTransactionStatus;
import com.vzw.inventory_service.exception.BusinessException;
import com.vzw.inventory_service.integration.catalog.CatalogClient;
import com.vzw.inventory_service.repository.InventoryItemRepository;
import com.vzw.inventory_service.repository.InventoryTransactionRepository;
import com.vzw.inventory_service.service.InventoryService;
import com.vzw.inventory_service.web.dto.InventoryDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class InventoryServiceImpl implements InventoryService {

    private final InventoryItemRepository itemRepo;
    private final InventoryTransactionRepository txRepo;
    private final CatalogClient catalogClient;

    public InventoryServiceImpl(InventoryItemRepository itemRepo,
                                InventoryTransactionRepository txRepo,
                                CatalogClient catalogClient) {
        this.itemRepo = itemRepo;
        this.txRepo = txRepo;
        this.catalogClient = catalogClient;
    }

    @Override
    public InventoryDto adjustStock(String sku, Long delta) {

        var variant = catalogClient.validateSku(sku);

        if (!"ACTIVE".equals(variant.getProductStatus())) {
            throw new BusinessException("Product not ACTIVE for SKU: " + sku);
        }

        InventoryItem item = itemRepo.findBySku(sku)
                .orElseGet(() -> {
                    InventoryItem i = new InventoryItem();
                    i.setSku(sku);
                    i.setProductId(variant.getProductId());
                    return i;
                });

        long newQty = item.getQuantity() + delta;
        if (newQty < 0) {
            throw new BusinessException("Inventory cannot go negative");
        }

        item.setQuantity(newQty);
        itemRepo.save(item);

        return InventoryDto.from(item);
    }

    @Override
    public boolean reserve(String txId, String sku, Long qty) {

        if (txRepo.existsByTxIdAndOperation(txId, InventoryOperation.RESERVE)) {
            return true;
        }

        InventoryItem item = itemRepo.findBySku(sku)
                .orElseThrow(() -> new BusinessException("SKU not found"));

        if (item.getAvailable() < qty) {
            return false;
        }

        item.setReserved(item.getReserved() + qty);
        itemRepo.save(item);

        saveTx(txId, sku, qty, InventoryOperation.RESERVE, InventoryTransactionStatus.DONE);
        return true;
    }

    @Override
    public boolean commit(String txId, String sku, Long qty) {

        if (txRepo.existsByTxIdAndOperation(txId, InventoryOperation.COMMIT)) {
            return true;
        }

        InventoryItem item = itemRepo.findBySku(sku)
                .orElseThrow(() -> new BusinessException("SKU not found"));

        item.setReserved(item.getReserved() - qty);
        item.setQuantity(item.getQuantity() - qty);
        itemRepo.save(item);

        saveTx(txId, sku, qty, InventoryOperation.COMMIT, InventoryTransactionStatus.DONE);
        return true;
    }

    @Override
    public boolean release(String txId, String sku, Long qty) {

        if (txRepo.existsByTxIdAndOperation(txId, InventoryOperation.RELEASE)) {
            return true;
        }

        InventoryItem item = itemRepo.findBySku(sku)
                .orElseThrow(() -> new BusinessException("SKU not found"));

        item.setReserved(item.getReserved() - qty);
        itemRepo.save(item);

        saveTx(txId, sku, qty, InventoryOperation.RELEASE, InventoryTransactionStatus.DONE);
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public InventoryDto getBySku(String sku) {
        InventoryItem item = itemRepo.findBySku(sku)
                .orElseThrow(() -> new BusinessException("SKU not found"));
        return InventoryDto.from(item);
    }

    private void saveTx(String txId, String sku, Long qty,
                        InventoryOperation op,
                        InventoryTransactionStatus status) {

        InventoryTransaction tx = new InventoryTransaction();
        tx.setTxId(txId);
        tx.setSku(sku);
        tx.setQuantity(qty);
        tx.setOperation(op);
        tx.setStatus(status);
        txRepo.save(tx);
    }
}
