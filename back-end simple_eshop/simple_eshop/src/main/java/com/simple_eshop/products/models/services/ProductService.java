package com.simple_eshop.products.models.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.simple_eshop.products.data.entities.ProductEntity;
import com.simple_eshop.products.data.repositories.ProductRepository;
import com.simple_eshop.products.models.dto.UpdateProductRequest;
import com.simple_eshop.warehouse.data.entities.InventoryEntity;
import com.simple_eshop.warehouse.data.repositories.InventoryRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;

    public ProductService(ProductRepository productRepository, InventoryRepository inventoryRepository){
        this.inventoryRepository = inventoryRepository;
        this.productRepository = productRepository;
    }

    public ProductEntity createProduct(String name ,List<String> tags, String description){
        ProductEntity product = new ProductEntity();
        product.setName(name);
        product.setDescription(description);
        product.setTags(tags);
        product = productRepository.save(product);

        InventoryEntity inventory = new InventoryEntity();
        inventory.setProduct(product);
        inventory.setQuantity(0);
        inventoryRepository.save(inventory);
        
        return product;
    }

    public void deleteProduct(Long productId){
        if(!productRepository.existsById(productId)){
            throw  new RuntimeException("Product not found!");
        }
        productRepository.deleteById(productId);
    }

    public ProductEntity updatedProduct(Long productId, UpdateProductRequest updatedData){
        
        ProductEntity existing = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product not found!!"));

        existing.setDescription(updatedData.getDescription());
        existing.setName(updatedData.getName());
        existing.setTags(updatedData.getTags());

        return productRepository.save(existing);
    }

    public List<ProductEntity> getAllProducts(){
        return productRepository.findAll(); 
    }

    public List<ProductEntity> getProductsByCategory(Long categoryId){
        return productRepository.findByCategoryId(categoryId);
    }

    public ProductEntity getProductById(Long id){
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found!"));
    }

}
