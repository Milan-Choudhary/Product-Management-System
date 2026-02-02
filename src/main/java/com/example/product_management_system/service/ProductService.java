package com.example.product_management_system.service;

import com.example.product_management_system.model.ProductModel;
import com.example.product_management_system.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Create
    public ProductModel addProduct(ProductModel product) {
        return repository.save(product);
    }

    // Read
    public List<ProductModel> getAllProducts() {
        return repository.findAll();
    }

    // Update
    public ProductModel updateProduct(String id, ProductModel product) {
        ProductModel existingProduct = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        existingProduct.setName(product.getName());
        existingProduct.setColour(product.getColour());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setQuantity(product.getQuantity());
        existingProduct.setType(product.getType());

        return repository.save(existingProduct);
    }

    // Delete
    public void deleteProductById(String id) {
        repository.deleteById(id);
    }
}
