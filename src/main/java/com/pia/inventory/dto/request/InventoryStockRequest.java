package com.pia.inventory.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

public record InventoryStockRequest(
        @NotBlank(message = "Product code cannot be blank")
        String productCode,

        @NotNull(message = "Sales channel must be selected")
        Long salesChannelId,

        @NotNull(message = "Current stock cannot be blank")
        @Min(value = 0, message = "Current stock cannot be negative")
        Integer currentStock,

        @NotNull(message = "Minimum stock level cannot be blank")
        @Min(value = 0, message = "Minimum stock level cannot be negative")
        Integer minimumStockLevel,

        @NotNull(message = "Maximum stock level cannot be blank")
        @Min(value = 1, message = "Maximum stock level must be at least 1")
        Integer maximumStockLevel,

        @PastOrPresent(message = "Last restock date cannot be in the future")
        LocalDate lastRestockDate
) {}
