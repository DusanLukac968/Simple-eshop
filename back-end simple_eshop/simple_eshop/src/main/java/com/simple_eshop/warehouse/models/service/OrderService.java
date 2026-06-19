package com.simple_eshop.warehouse.models.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.simple_eshop.products.data.entities.ProductEntity;
import com.simple_eshop.products.data.repositories.ProductRepository;
import com.simple_eshop.warehouse.data.entities.OrderEntity;
import com.simple_eshop.warehouse.data.entities.OrderItemEntity;
import com.simple_eshop.warehouse.data.repositories.InventoryRepository;
import com.simple_eshop.warehouse.data.repositories.OrderRepository;
import com.simple_eshop.warehouse.models.dto.OrderItemRequest;
import com.simple_eshop.warehouse.models.dto.OrderRequest;

import jakarta.transaction.Transactional;

@Service
public class OrderService {

    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;
    private final InventoryService inventoryService;
    private final OrderRepository orderRepository;


    public OrderService(ProductRepository productRepository, InventoryRepository inventoryRepository, InventoryService inventoryService, OrderRepository orderRepository){
        this.productRepository = productRepository;
        this.inventoryRepository = inventoryRepository;
        this.inventoryService = inventoryService;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public void createOrder(OrderRequest request){

        OrderEntity order = new OrderEntity();
        order.setEmail(request.getEmail());
        order.setPhone(request.getPhone());
        order.setPaymentMethod(request.getPaymentMethod());
        order.setFirstName(request.getFisrtName());
        order.setLastName(request.getLastName());
        order.setStreet(request.getStreet());
        order.setCity(request.getCity());
        order.setZipCode(request.getZipCode());


        List<OrderItemEntity> items = new ArrayList<>();

        for (OrderItemRequest itemRequest : request.getItems()){
            ProductEntity product = productRepository.findById(itemRequest.getProductId()).orElseThrow(()-> new RuntimeException("Product not found!"));

            inventoryService.removeFromMultipleWarehouses(product.getId(), itemRequest.getQuantity());

            OrderItemEntity orderItem = new OrderItemEntity();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(itemRequest.getQuantity());

            items.add(orderItem);
        }

        order.setItems(items);              

        order = orderRepository.save(order);

        order.setOrderNumber(generateOrderNumber(order.getId()));

        orderRepository.save(order);

    }

    private String generateOrderNumber(Long id){
        return "OR" + String.format("ˇ%06d",id);
    }
}
