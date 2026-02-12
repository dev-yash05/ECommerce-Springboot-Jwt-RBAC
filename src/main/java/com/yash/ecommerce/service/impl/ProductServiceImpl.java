package com.yash.ecommerce.service.impl;

import com.yash.ecommerce.entity.Product;
import com.yash.ecommerce.entity.User;
import com.yash.ecommerce.repository.ProductRepository;
import com.yash.ecommerce.repository.UserRepository;
import com.yash.ecommerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Override
    public Product createProduct(String name, Double price, Integer stock) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        User seller = userRepository.findByEmail(email)
                .orElseThrow();

        Product product = Product.builder()
                .name(name)
                .price(price)
                .stock(stock)
                .seller(seller)
                .build();

        return productRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
