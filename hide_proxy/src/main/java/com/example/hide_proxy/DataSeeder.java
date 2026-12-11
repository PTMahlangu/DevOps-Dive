package com.example.hide_proxy;

import com.example.hide_proxy.model.Product;
import com.example.hide_proxy.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository repository;

    public DataSeeder(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        // Only seed if the table is empty
        if (repository.count() == 0) {
            repository.save(new Product("Laptop",     999.99, "Electronics"));
            repository.save(new Product("Headphones", 149.99, "Electronics"));
            repository.save(new Product("Desk Chair", 299.99, "Furniture"));
            repository.save(new Product("Coffee Mug",  12.99, "Kitchen"));
        }
    }
}
