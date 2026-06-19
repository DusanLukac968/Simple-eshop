package com.simple_eshop.warehouse.models.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.simple_eshop.products.data.entities.ProductEntity;
import com.simple_eshop.warehouse.data.entities.StockMovementEntity;
import com.simple_eshop.warehouse.data.enums.StockMovementReason;
import com.simple_eshop.warehouse.data.repositories.StockMovementRepository;

@Service
public class StockMovementService {

    private final StockMovementRepository stockMovementRepository;

    public StockMovementService(StockMovementRepository stockMovementRepository){
        this.stockMovementRepository = stockMovementRepository;
    }

    public void createStockmovement(ProductEntity product, int change, StockMovementReason reason){

        StockMovementEntity movement = new StockMovementEntity();
        movement.setProduct(product);
        movement.setChange(change);
        movement.setReason(reason);
        movement.setCreatedAt(LocalDateTime.now());

        stockMovementRepository.save(movement);
    }

}
