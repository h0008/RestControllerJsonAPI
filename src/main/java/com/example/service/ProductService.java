package com.example.service;

import com.example.model.Product;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    
    private List<Product> products;

    public ProductService() {
        this.products = new ArrayList<>();
        products.add(new Product(1, "Laptop Dell", 1500.0));
        products.add(new Product(2, "iPhone 15", 1200.0));
        products.add(new Product(3, "Chuột Logitech", 25.0));
    }

    public List<Product> getAllProducts() {
        return products;
    }
}
