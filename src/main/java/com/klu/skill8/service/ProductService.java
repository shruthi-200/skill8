package com.klu.skill8.service;

import com.klu.skill8.entity.Product;
import com.klu.skill8.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public List<Product> getByCategory(String category) {
        return repository.findByCategory(category);
    }

    public List<Product> getByPriceRange(double min, double max) {
        return repository.findByPriceBetween(min, max);
    }

    public List<Product> getSortedProducts() {
        return repository.getAllSortedByPrice();
    }

    public List<Product> getExpensiveProducts(double price) {
        return repository.getProductsAbovePrice(price);
    }
}