package com.simple_eshop.warehouse.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.simple_eshop.warehouse.data.entities.StockMovementEntity;

public interface StockMovementRepository extends JpaRepository<StockMovementEntity, Long> {

}
