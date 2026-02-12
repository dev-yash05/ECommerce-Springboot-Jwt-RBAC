package com.yash.ecommerce.service;

import com.yash.ecommerce.entity.Order;

import java.util.List;

public interface OrderService {

    Order createOrder(Double totalAmount);

    List<Order> getMyOrders();

    List<Order> getAllOrders();
}
