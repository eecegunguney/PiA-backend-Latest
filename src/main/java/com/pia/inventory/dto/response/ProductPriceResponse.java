package com.pia.inventory.dto.response;

import java.math.BigDecimal;

public record ProductPriceResponse(
        Long productPriceId,
        String productCode,
        String productName,
        Integer year,
        BigDecimal price
) {}
