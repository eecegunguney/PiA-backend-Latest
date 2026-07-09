package com.pia.inventory.dto.request;

import com.pia.inventory.enums.ChannelType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SalesChannelRequest(
        @NotBlank(message = "Channel name cannot be blank")
        @Size(min = 2, max = 150, message = "Channel name must be between 2 and 150 characters")
        String channelName,

        @NotNull(message = "Channel type must be selected")
        ChannelType channelType,

        @Size(max = 100, message = "City name cannot exceed 100 characters")
        String city,

        @Size(max = 100, message = "District name cannot exceed 100 characters")
        String district
) {}
