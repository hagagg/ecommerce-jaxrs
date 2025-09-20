package com.hagag.ecommercejaxrs.service;

import com.hagag.ecommercejaxrs.model.Product;

import java.util.List;

public interface ProductService {
    
    Product createProduct(Product product);

    List<Product> getAllProducts();

    Product getProductById(Long id);
}
