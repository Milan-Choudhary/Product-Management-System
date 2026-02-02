package com.example.product_management_system.controller;

import com.example.product_management_system.model.ProductModel;
import com.example.product_management_system.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // Create Product
    @PostMapping
    public ResponseEntity<ProductModel> addProduct(@Valid @RequestBody ProductModel product) {
        return new ResponseEntity<>(service.addProduct(product), HttpStatus.CREATED);
    }

    // Get All Products
    @GetMapping
    public ResponseEntity<List<ProductModel>> getAllProducts() {
        return ResponseEntity.ok(service.getAllProducts());
    }

    // Update Product
    @PutMapping("/{id}")
    public ResponseEntity<ProductModel> updateProduct(
            @PathVariable String id,
            @RequestBody ProductModel product) {

        return ResponseEntity.ok(service.updateProduct(id, product));
    }

    // Delete Product
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable String id) {
        service.deleteProductById(id);
        return ResponseEntity.ok("Product deleted successfully");
    }
}
