package com.simple_eshop.products.data.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.simple_eshop.products.data.entities.CategoryEntity;

public interface CategoryRepository  extends JpaRepository<CategoryEntity, Long>{

    

}
