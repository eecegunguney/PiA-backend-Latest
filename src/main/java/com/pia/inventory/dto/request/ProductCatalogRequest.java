package com.pia.inventory.dto.request;

import com.pia.inventory.enums.InventoryCategory;
import com.pia.inventory.enums.ProductType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductCatalogRequest(
        @NotBlank(message = "Ürün kodu zorunludur")
        @Pattern(regexp = "^[A-Z0-9-]+$", message = "Ürün kodu sadece büyük harf, rakam ve tire içerebilir")
        String productCode,

        @NotBlank(message = "Ürün adı zorunludur")
        @Size(min = 2, max = 150)
        String productName,

        @NotNull(message = "Ürün tipi seçilmelidir")
        ProductType productType,

        @NotNull(message = "Envanter kategorisi seçilmelidir")
        InventoryCategory inventoryCategory,

        @NotNull(message = "Fiyat zorunludur")
        @DecimalMin(value = "0.01", message = "Fiyat 0'dan büyük olmalıdır")
        BigDecimal basePrice
) {}
