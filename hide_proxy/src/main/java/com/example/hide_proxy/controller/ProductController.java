package com.example.hide_proxy.controller;

import com.example.hide_proxy.model.Product;
import com.example.hide_proxy.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public Map<String, Object> getAllProducts() {
        List<Product> products = productService.findAll();
        return Map.of(
                "status", "success",
                "count", products.size(),
                "data", products
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getProductById(@PathVariable Long id) {
        return productService.findById(id)
                .map(p -> ResponseEntity.ok(Map.of("status", "success", "data", (Object) p)))
                .orElse(ResponseEntity.status(404).body(Map.of("status", "error", "message", "Product not found")));
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createProduct(@RequestBody Product product) {
        Product saved = productService.save(product);
        return ResponseEntity.status(201).body(Map.of("status", "success", "data", saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteProduct(@PathVariable Long id) {
        if (productService.findById(id).isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("status", "error", "message", "Product not found"));
        }
        productService.deleteById(id);
        return ResponseEntity.ok(Map.of("status", "success", "message", "Product deleted"));
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP", "service", "hide-proxy");
    }
}
