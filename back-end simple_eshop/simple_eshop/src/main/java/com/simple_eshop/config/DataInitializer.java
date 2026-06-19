package com.simple_eshop.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.simple_eshop.products.data.entities.CategoryEntity;
import com.simple_eshop.products.data.repositories.CategoryRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initCategories(CategoryRepository categoryRepository){
        return args -> {
            if(categoryRepository.count() == 0){
                String[] categories = {
                    "Electronics",
                    "Clothes",
                    "Games",
                    "Food",
                    "Books",
                };
                for(String name : categories){
                    CategoryEntity category = new CategoryEntity();
                    category.setName(name);
                    categoryRepository.save(category);
                }
                System.out.println("Categories created!");
            }
        };
    }
}
