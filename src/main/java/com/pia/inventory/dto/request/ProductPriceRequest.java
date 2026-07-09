package com.pia.inventory.dto.request;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductPriceRequest(
        @NotBlank(message = "Product code cannot be blank")
        String productCode,

        @NotNull(message = "Year cannot be blank")
        @Min(value = 2000, message = "Year must be 2000 or later")
        @Max(value = 2100, message = "Year must be 2100 or earlier")
        Integer year,

        @NotNull(message = "Price cannot be blank")
        @DecimalMin(value = "0.01", message = "Price must be greater than 0")
        @Digits(integer = 8, fraction = 2, message = "Price can have maximum 8 integer digits and 2 decimal places")
        BigDecimal price
) {}
