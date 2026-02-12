package com.yash.ecommerce.controller;

import com.yash.ecommerce.dto.OrderRequest;
import com.yash.ecommerce.entity.Order;
import com.yash.ecommerce.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // BUYER → Create order
    @PreAuthorize("hasAuthority('ORDER_CREATE')")
    @PostMapping
    public ResponseEntity<Order> createOrder(
            @RequestBody OrderRequest request) {

        Order order = orderService.createOrder(
                request.getTotalAmount()
        );

        return ResponseEntity.ok(order);
    }

    // BUYER → View own orders
    @PreAuthorize("hasAuthority('ORDER_VIEW_OWN')")
    @GetMapping("/my")
    public ResponseEntity<List<Order>> getMyOrders() {

        return ResponseEntity.ok(orderService.getMyOrders());
    }

    // ADMIN → View all orders
    @PreAuthorize("hasAuthority('ORDER_VIEW_ALL')")
    @GetMapping("/all")
    public ResponseEntity<List<Order>> getAllOrders() {

        return ResponseEntity.ok(orderService.getAllOrders());
    }
}
