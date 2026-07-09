package com.pia.inventory.dto.response;

import java.time.LocalDate;

public record InventoryStockResponse(
        Long stockId,
        String productCode,
        String productName,
        Long salesChannelId,
        String channelName,
        Integer currentStock,
        Integer minimumStockLevel,
        Integer maximumStockLevel,
        LocalDate lastRestockDate
) {}
