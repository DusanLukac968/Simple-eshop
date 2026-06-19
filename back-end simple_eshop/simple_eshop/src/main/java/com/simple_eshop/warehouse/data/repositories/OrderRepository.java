package com.simple_eshop.warehouse.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.simple_eshop.warehouse.data.entities.OrderEntity;

public interface OrderRepository  extends JpaRepository<OrderEntity, Long>{

}
