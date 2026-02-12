package com.yash.ecommerce.controller;

import com.yash.ecommerce.dto.ProductRequest;
import com.yash.ecommerce.entity.Product;
import com.yash.ecommerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // SELLER → Create product
    @PreAuthorize("hasAuthority('PRODUCT_CREATE')")
    @PostMapping
    public ResponseEntity<Product> createProduct(
            @RequestBody ProductRequest request) {

        Product product = productService.createProduct(
                request.getName(),
                request.getPrice(),
                request.getStock()
        );

        return ResponseEntity.ok(product);
    }

    // BUYER & SELLER → View products
    @PreAuthorize("hasAuthority('PRODUCT_VIEW')")
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    // SELLER → Delete product
    @PreAuthorize("hasAuthority('PRODUCT_DELETE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable Long id) {

        productService.deleteProduct(id);
        return ResponseEntity.ok("Product deleted successfully");
    }
}

