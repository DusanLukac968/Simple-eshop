package com.simple_eshop.products.models.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.simple_eshop.products.data.entities.CategoryEntity;
import com.simple_eshop.products.data.repositories.CategoryRepository;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    

    public CategoryService (CategoryRepository categoryRepository){
        this.categoryRepository = categoryRepository;
    }

    public List<CategoryEntity> getAllCategories(){
        return categoryRepository.findAll();
    }

    public CategoryEntity getCategoryById(Long id){
        return categoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Category not found!"));
    }
}
