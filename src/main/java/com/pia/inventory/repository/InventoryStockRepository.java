package com.pia.inventory.repository;

import com.pia.inventory.entity.InventoryStock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InventoryStockRepository
    extends JpaRepository<InventoryStock, Long>,JpaSpecificationExecutor<InventoryStock>{

    List<InventoryStock> findBySalesChannel_SalesChannelId(Long salesChannelId);
}
