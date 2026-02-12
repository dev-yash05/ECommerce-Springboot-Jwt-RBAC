package com.yash.ecommerce.service.impl;

import com.yash.ecommerce.entity.Order;
import com.yash.ecommerce.entity.User;
import com.yash.ecommerce.repository.OrderRepository;
import com.yash.ecommerce.repository.UserRepository;
import com.yash.ecommerce.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    @Override
    public Order createOrder(Double totalAmount) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        User buyer = userRepository.findByEmail(email)
                .orElseThrow();

        Order order = Order.builder()
                .totalAmount(totalAmount)
                .status("CREATED")
                .buyer(buyer)
                .build();

        return orderRepository.save(order);
    }

    @Override
    public List<Order> getMyOrders() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        User buyer = userRepository.findByEmail(email)
                .orElseThrow();

        return orderRepository.findAll()
                .stream()
                .filter(order -> order.getBuyer().getId().equals(buyer.getId()))
                .toList();
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
