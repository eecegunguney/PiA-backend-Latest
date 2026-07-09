package com.pia.inventory.dto.response;

public record InventoryStockItem(
        String productCode,
        String productName,
        Integer currentStock,
        Integer minimumStockLevel,
        Integer maximumStockLevel
) {}
