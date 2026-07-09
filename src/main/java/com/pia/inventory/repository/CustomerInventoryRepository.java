package com.pia.inventory.repository;

import com.pia.inventory.entity.CustomerInventory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

@Repository

public interface CustomerInventoryRepository
    extends JpaRepository<CustomerInventory, Long>,JpaSpecificationExecutor<CustomerInventory>
{
    Page<CustomerInventory> findByCustomerCustomerId(Long customerId, Pageable pageable);
}
