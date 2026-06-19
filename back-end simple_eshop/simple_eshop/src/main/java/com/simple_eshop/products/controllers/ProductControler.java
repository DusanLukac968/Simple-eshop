package com.simple_eshop.products.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.simple_eshop.products.data.entities.CategoryEntity;
import com.simple_eshop.products.data.entities.ProductEntity;
import com.simple_eshop.products.models.services.CategoryService;
import com.simple_eshop.products.models.services.ProductService;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "https://localhost:5173")
public class ProductControler {
    private final ProductService productService;
    private final CategoryService categoryService;

    public ProductControler(ProductService productService, CategoryService categoryService){
        this.productService = productService;
        this.categoryService = categoryService;
    }

    @GetMapping("category/{categoryId}")
    public List<ProductEntity> getProductsByCategory(
        @PathVariable Long categoryId) {
            return productService.getProductsByCategory(categoryId);
        }

    @GetMapping("/{id}")
    public ProductEntity getProducById(
        @PathVariable Long id){
            return productService.getProductById(id);
        }
}


