package com.pia.inventory.repository;

import com.pia.inventory.entity.Customer;
import com.pia.inventory.enums.CustomerType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    @Query("SELECT c FROM Customer c WHERE " +
           "(CAST(:search AS string) IS NULL OR " +
           " LOWER(c.firstName) LIKE LOWER(CONCAT('%', CAST(:search AS string), '%')) OR " +
           " LOWER(c.lastName) LIKE LOWER(CONCAT('%', CAST(:search AS string), '%')) OR " +
           " LOWER(c.email) LIKE LOWER(CONCAT('%', CAST(:search AS string), '%')) OR " +
           " LOWER(c.phoneNumber) LIKE LOWER(CONCAT('%', CAST(:search AS string), '%'))) AND " +
           "(CAST(:city AS string) IS NULL OR c.city = :city) AND " +
           "(:customerType IS NULL OR c.customerType = :customerType)")
    Page<Customer> searchAndFilter(
            @Param("search") String search,
            @Param("city") String city,
            @Param("customerType") CustomerType customerType,
            Pageable pageable);
}
