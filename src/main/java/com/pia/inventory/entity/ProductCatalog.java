package com.pia.inventory.entity;

import com.pia.inventory.enums.InventoryCategory;
import com.pia.inventory.enums.ProductType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "product_catalog")
@Getter
@Setter
@NoArgsConstructor
public class ProductCatalog {

    @Id
    @Column(name = "product_code", length = 20, nullable = false)
    @NotBlank(message = "Product code cannot be blank")
    @Size(min = 2, max = 20, message = "Product code must be between 2 and 20 characters")
    @Pattern(regexp = "^[A-Z0-9-]+$", message = "Product code must contain only uppercase letters, numbers, and hyphens")
    private String productCode;

    @Column(name = "product_name", nullable = false, length = 150)
    @NotBlank(message = "Product name cannot be blank")
    @Size(min = 2, max = 150, message = "Product name must be between 2 and 150 characters")
    private String productName;

    @Enumerated(EnumType.STRING)
    @Column(name = "product_type", nullable = false, length = 30)
    @NotNull(message = "Product type must be selected")
    private ProductType productType;

    @Enumerated(EnumType.STRING)
    @Column(name = "inventory_category", nullable = false, length = 30)
    @NotNull(message = "Inventory category must be selected")
    private InventoryCategory inventoryCategory;

    @Column(name = "base_price", nullable = false, precision = 10, scale = 2)
    @NotNull(message = "Base price cannot be blank")
    @DecimalMin(value = "0.01", message = "Base price must be greater than 0")
    @Digits(integer = 8, fraction = 2, message = "Base price can have maximum 8 integer digits and 2 decimal places")
    private BigDecimal basePrice;
}
