package com.pia.inventory.repository;

import com.pia.inventory.entity.ProductPrice;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductPriceRepository extends JpaRepository<ProductPrice, Long> {

    List<ProductPrice> findByProduct_ProductCode(String productCode);

    Optional<ProductPrice> findByProduct_ProductCodeAndYear(String productCode, Integer year);
}