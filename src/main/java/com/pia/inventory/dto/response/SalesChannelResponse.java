package com.pia.inventory.dto.response;

import com.pia.inventory.enums.ChannelType;

public record SalesChannelResponse(
        Long salesChannelId,
        String channelName,
        ChannelType channelType,
        String city,
        String district
) {}
