package com.pia.inventory.dto.request;

import com.pia.inventory.enums.CustomerInventoryStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

public record CustomerInventoryRequest(
        @NotNull(message = "Customer must be selected")
        Long customerId,

        @NotBlank(message = "Product code cannot be blank")
        String productCode,

        @NotNull(message = "Sales channel must be selected")
        Long salesChannelId,

        @NotNull(message = "Order date cannot be blank")
        @PastOrPresent(message = "Order date cannot be in the future")
        LocalDate orderDate,

        @NotNull(message = "Status must be selected")
        CustomerInventoryStatus status
) {}
