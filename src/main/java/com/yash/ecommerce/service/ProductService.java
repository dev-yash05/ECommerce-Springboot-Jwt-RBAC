package com.yash.ecommerce.service;

import com.yash.ecommerce.entity.Product;

import java.util.List;

public interface ProductService {

    Product createProduct(String name, Double price, Integer stock);

    List<Product> getAllProducts();

    void deleteProduct(Long id);
}

