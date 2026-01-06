package com.vzw.inventory_service.web.controller;


/*import com.vzw.inventory_service.service.InventoryService;
import com.vzw.inventory_service.web.dto.AdjustInventoryRequest;
import com.vzw.inventory_service.web.dto.InventoryDto;
import com.vzw.inventory_service.web.dto.ReserveRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    // Admin create/adjust
    @PostMapping("/admin/items")
    public ResponseEntity<InventoryDto> createOrAdjust(@Valid @RequestBody AdjustInventoryRequest req) {
        InventoryDto dto = inventoryService.createOrUpdateItem(req.getSku(), req.getProductId(), req.getQuantityDelta());
        return ResponseEntity.ok(dto);
    }

    // Admin read
    @GetMapping("/admin/items/{sku}")
    public ResponseEntity<InventoryDto> getAdmin(@PathVariable String sku) {
        return ResponseEntity.ok(inventoryService.getBySku(sku));
    }

    // Public/internal read
    @GetMapping("/{sku}")
    public ResponseEntity<InventoryDto> get(@PathVariable String sku) {
        return ResponseEntity.ok(inventoryService.getBySku(sku));
    }

    // Reserve
    @PostMapping("/reserve")
    public ResponseEntity<Map<String, Object>> reserve(@Valid @RequestBody ReserveRequest req) {
        boolean ok = inventoryService.reserve(req.getTxId(), req.getSku(), req.getQuantity());
        return ResponseEntity.ok(Map.of("reserved", ok));
    }

    // Release
    @PostMapping("/release")
    public ResponseEntity<Map<String, Object>> release(@Valid @RequestBody ReserveRequest req) {
        boolean ok = inventoryService.release(req.getTxId(), req.getSku(), req.getQuantity());
        return ResponseEntity.ok(Map.of("released", ok));
    }

    // Commit
    @PostMapping("/commit")
    public ResponseEntity<Map<String, Object>> commit(@Valid @RequestBody ReserveRequest req) {
        boolean ok = inventoryService.commit(req.getTxId(), req.getSku(), req.getQuantity());
        return ResponseEntity.ok(Map.of("committed", ok));
    }
}*/




import com.vzw.inventory_service.service.InventoryService;
import com.vzw.inventory_service.web.dto.AdjustInventoryRequest;
import com.vzw.inventory_service.web.dto.ApiResponse;
import com.vzw.inventory_service.web.dto.InventoryDto;
import com.vzw.inventory_service.web.dto.ReserveRequest;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/inventory")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    @PostMapping("/admin/adjust")
    public InventoryDto adjust(@RequestBody AdjustInventoryRequest req) {
        return service.adjustStock(req.getSku(), req.getQuantityDelta());
    }

    /*@PostMapping("/reserve")
    public Map<String, Boolean> reserve(@RequestBody ReserveRequest req) {
        return Map.of("reserved",
                service.reserve(req.getTxId(), req.getSku(), req.getQuantity()));
    }*/
    @PostMapping("/reserve")
    public ApiResponse reserve(@RequestBody ReserveRequest req) {

        boolean reserved = service.reserve(
                req.getTxId(), req.getSku(), req.getQuantity());

        if (reserved) {
            return new ApiResponse(true, "Inventory reserved successfully");
        }
        return new ApiResponse(false, "Insufficient inventory available");
    }

    @PostMapping("/commit")
    public Map<String, Boolean> commit(@RequestBody ReserveRequest req) {
        return Map.of("committed",
                service.commit(req.getTxId(), req.getSku(), req.getQuantity()));
    }

    /*@PostMapping("/release")
    public Map<String, Boolean> release(@RequestBody ReserveRequest req) {
        return Map.of("released",
                service.release(req.getTxId(), req.getSku(), req.getQuantity()));
    }*/
    @PostMapping("/release")
    public ApiResponse release(@RequestBody ReserveRequest req) {

        service.release(req.getTxId(), req.getSku(), req.getQuantity());

        return new ApiResponse(true, "Inventory released successfully");
    }


    @GetMapping("/{sku}")
    public InventoryDto get(@PathVariable String sku) {
        return service.getBySku(sku);
    }
}


