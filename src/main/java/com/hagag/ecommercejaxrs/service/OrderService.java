package com.hagag.ecommercejaxrs.service;

import com.hagag.ecommercejaxrs.dto.OrderRequestDto;
import com.hagag.ecommercejaxrs.model.Order;

import java.util.List;

public interface OrderService {
    
    Order createOrder(OrderRequestDto dto);

    List<Order> getAllOrders();

    Order getOrderById(Long id);

    List<Order> getOrdersByProductId(Long productId);
}
