package com.simple_eshop.warehouse.data.repositories;

import java.util.Optional;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.simple_eshop.warehouse.data.entities.InventoryEntity;

public interface InventoryRepository extends JpaRepository<InventoryEntity, Long>{

    Optional<InventoryEntity> findByProductIdAndWarehouseId(Long productId, Long warehouseId);

    List<InventoryEntity> findByProductId(Long productId);
}
