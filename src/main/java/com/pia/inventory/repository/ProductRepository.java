package com.pia.inventory.repository;

import com.pia.inventory.entity.ProductCatalog;
import com.pia.inventory.enums.ProductType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductCatalog, String> {

    @Query("SELECT p FROM ProductCatalog p WHERE " +
           "(CAST(:search AS string) IS NULL OR " +
           " LOWER(p.productCode) LIKE LOWER(CONCAT('%', CAST(:search AS string), '%')) OR " +
           " LOWER(p.productName) LIKE LOWER(CONCAT('%', CAST(:search AS string), '%'))) AND " +
           "(:productType IS NULL OR p.productType = :productType)")
    List<ProductCatalog> searchAndFilter(
            @Param("search") String search,
            @Param("productType") ProductType productType);
}
