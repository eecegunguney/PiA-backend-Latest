package com.pia.inventory.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(
        name = "inventory_stock",
        uniqueConstraints = @UniqueConstraint(columnNames = {"product_code", "sales_channel_id"})
)
@Getter
@Setter
@NoArgsConstructor
public class InventoryStock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "stock_id")
    private Long stockId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_code", referencedColumnName = "product_code", nullable = false)
    @NotNull(message = "Product must be selected")
    private ProductCatalog product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sales_channel_id", nullable = false)
    @NotNull(message = "Sales channel must be selected")
    private SalesChannel salesChannel;

    @Column(name = "current_stock", nullable = false)
    @NotNull(message = "Current stock cannot be blank")
    @Min(value = 0, message = "Current stock cannot be negative")
    private Integer currentStock;

    @Column(name = "minimum_stock_level", nullable = false)
    @NotNull(message = "Minimum stock level cannot be blank")
    @Min(value = 0, message = "Minimum stock level cannot be negative")
    private Integer minimumStockLevel;

    @Column(name = "maximum_stock_level", nullable = false)
    @NotNull(message = "Maximum stock level cannot be blank")
    @Min(value = 1, message = "Maximum stock level must be at least 1")
    private Integer maximumStockLevel;

    @Column(name = "last_restock_date")
    @PastOrPresent(message = "Last restock date cannot be in the future")
    private LocalDate lastRestockDate;
}
