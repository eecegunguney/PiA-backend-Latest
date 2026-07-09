package com.pia.inventory.dto.response;

import com.pia.inventory.enums.InventoryCategory;
import com.pia.inventory.enums.ProductType;

import java.math.BigDecimal;

public record ProductCatalogResponse(
        String productCode,
        String productName,
        ProductType productType,
        InventoryCategory inventoryCategory,
        BigDecimal basePrice
) {}
