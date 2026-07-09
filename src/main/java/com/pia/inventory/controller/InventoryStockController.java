package com.pia.inventory.controller;

import com.pia.inventory.dto.request.InventoryStockRequest;
import com.pia.inventory.dto.response.InventoryStockResponse;
import com.pia.inventory.dto.response.SalesChannelStockResponse;
import com.pia.inventory.service.InventoryStockService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory-stocks")
public class InventoryStockController {

    private final InventoryStockService inventoryStockService;

    public InventoryStockController(InventoryStockService inventoryStockService) {
        this.inventoryStockService = inventoryStockService;
    }

    @GetMapping
    public ResponseEntity<List<InventoryStockResponse>> getAll() {
        return ResponseEntity.ok(inventoryStockService.getAll());
    }

    @GetMapping("/{stockId}")
    public ResponseEntity<InventoryStockResponse> getById(@PathVariable Long stockId) {
        return ResponseEntity.ok(inventoryStockService.getById(stockId));
    }

    @GetMapping("/sales-channel/{salesChannelId}")
    public ResponseEntity<List<InventoryStockResponse>> getBySalesChannel(@PathVariable Long salesChannelId) {
        return ResponseEntity.ok(inventoryStockService.getBySalesChannel(salesChannelId));
    }

    @GetMapping("/grouped-by-sales-channel")
    public ResponseEntity<List<SalesChannelStockResponse>> getAllGroupedBySalesChannel() {
        return ResponseEntity.ok(inventoryStockService.getAllGroupedBySalesChannel());
    }

    @PostMapping
    public ResponseEntity<InventoryStockResponse> create(@Valid @RequestBody InventoryStockRequest request) {
        return ResponseEntity.ok(inventoryStockService.create(request));
    }

    @PutMapping("/{stockId}")
    public ResponseEntity<InventoryStockResponse> update(@PathVariable Long stockId, @Valid @RequestBody InventoryStockRequest request) {
        return ResponseEntity.ok(inventoryStockService.update(stockId, request));
    }

    @DeleteMapping("/{stockId}")
    public ResponseEntity<Void> delete(@PathVariable Long stockId) {
        inventoryStockService.delete(stockId);
        return ResponseEntity.noContent().build();
    }
}
