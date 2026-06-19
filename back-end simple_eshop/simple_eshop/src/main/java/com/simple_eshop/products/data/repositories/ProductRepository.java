package com.simple_eshop.products.data.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.simple_eshop.products.data.entities.ProductEntity;

public interface ProductRepository  extends JpaRepository<ProductEntity, Long>{

    List<ProductEntity> findByCategoryId(Long categoryId);
    
}
