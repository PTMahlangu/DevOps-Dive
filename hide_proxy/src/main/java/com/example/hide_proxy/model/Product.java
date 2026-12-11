package com.example.hide_proxy.model;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Double price;

    @Column(nullable = false)
    private String category;

    public Product() {}

    public Product(String name, Double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public Long getId()             { return id; }
    public String getName()         { return name; }
    public Double getPrice()        { return price; }
    public String getCategory()     { return category; }

    public void setId(Long id)              { this.id = id; }
    public void setName(String name)        { this.name = name; }
    public void setPrice(Double price)      { this.price = price; }
    public void setCategory(String cat)     { this.category = cat; }
}
