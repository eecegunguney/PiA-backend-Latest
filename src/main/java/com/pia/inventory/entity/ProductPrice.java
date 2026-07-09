package com.pia.inventory.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(
        name = "product_price",
        uniqueConstraints = @UniqueConstraint(columnNames = {"product_code", "year"})
)
@Getter
@Setter
@NoArgsConstructor
public class ProductPrice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_price_id")
    private Long productPriceId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_code", referencedColumnName = "product_code", nullable = false)
    @NotNull(message = "Product must be selected")
    private ProductCatalog product;

    @Column(name = "year", nullable = false)
    @NotNull(message = "Year cannot be blank")
    @Min(value = 2000, message = "Year must be 2000 or later")
    @Max(value = 2100, message = "Year must be 2100 or earlier")
    private Integer year;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    @NotNull(message = "Price cannot be blank")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    @Digits(integer = 8, fraction = 2, message = "Price can have maximum 8 integer digits and 2 decimal places")
    private BigDecimal price;
}
