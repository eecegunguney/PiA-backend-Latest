package com.pia.inventory.dto.response;

import java.util.List;

public record SalesChannelStockResponse(
        Long salesChannelId,
        String channelName,
        List<InventoryStockItem> products
) {}
