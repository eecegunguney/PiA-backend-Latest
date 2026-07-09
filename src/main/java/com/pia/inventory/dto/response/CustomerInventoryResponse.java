package com.pia.inventory.dto.response;

import com.pia.inventory.enums.CustomerInventoryStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record CustomerInventoryResponse(
        Long customerInventoryId,
        Long customerId,
        String customerFullName,
        String productCode,
        String productName,
        Long salesChannelId,
        String channelName,
        LocalDate orderDate,
        CustomerInventoryStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
