package com.simple_eshop.warehouse.models.service;

import org.springframework.stereotype.Service;

import com.simple_eshop.products.data.repositories.ProductRepository;
import com.simple_eshop.warehouse.data.entities.InventoryEntity;
import com.simple_eshop.warehouse.data.enums.StockMovementReason;
import com.simple_eshop.warehouse.data.repositories.InventoryRepository;
import com.simple_eshop.warehouse.data.repositories.WarehouseRepository;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;
    private final StockMovementService stockMovementService;


    public InventoryService(InventoryRepository inventoryRepository, ProductRepository productRepository, WarehouseRepository warehouseRepository, StockMovementService stockMovementService){
        this.inventoryRepository = inventoryRepository;
        this.productRepository = productRepository;
        this.warehouseRepository = warehouseRepository;
        this.stockMovementService = stockMovementService;
    }


    public void addStock(Long productId, Long warehouseId, int quantity){
        InventoryEntity inventory = inventoryRepository.findByProductIdAndWarehouseId(productId, warehouseId).orElse(null);

        if(inventory != null){
            inventory.setQuantity(inventory.getQuantity() + quantity);
        } else {
            inventory = new InventoryEntity();
            inventory.setProduct(productRepository.findById(productId).orElseThrow());
            inventory.setWarehouse(warehouseRepository.findById(warehouseId).orElseThrow());
            inventory.setQuantity(quantity);
        }

        inventoryRepository.save(inventory);
    }

    public void removeFromStock(Long productId, Long warehouseId, int quantity){
        InventoryEntity inventory = inventoryRepository.findByProductIdAndWarehouseId(productId, warehouseId).orElseThrow();

        if(inventory.getQuantity() < quantity){
            throw new RuntimeException("Not enought on stock");
        }

        inventory.setQuantity(inventory.getQuantity() - quantity);


        inventoryRepository.save(inventory);
    }

    public void removeFromMultipleWarehouses(Long productId, int quantity){
        

        var inventories = inventoryRepository.findByProductId(productId);

        int totalStock = inventories.stream().mapToInt(InventoryEntity:: getQuantity).sum();

        if(totalStock < quantity){
            throw new RuntimeException("Not enought on stock!");
        }

        int remaining = quantity;

        for(InventoryEntity inv : inventories) {

            if(remaining <= 0) break;

            int avaiable = inv.getQuantity();

            if(avaiable >= remaining){
                inv.setQuantity(avaiable - remaining);
                inventoryRepository.save(inv);

                stockMovementService.createStockmovement(inv.getProduct(), -remaining, StockMovementReason.ORDER);

                remaining = 0;
            } else {
                inv.setQuantity(0);
                inventoryRepository.save(inv);

                stockMovementService.createStockmovement(inv.getProduct(), -avaiable, StockMovementReason.ORDER);

                remaining -= avaiable;
            }
        }
    }

}
