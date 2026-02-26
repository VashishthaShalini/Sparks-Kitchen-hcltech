package com.foodapp.backend.service;

import com.foodapp.backend.model.Order;
import java.util.List;

public interface OrderService {

    Order placeOrder(Long userId);
    
    List<Order> getOrdersByUserId(Long userId);
    
    Order placeOrderByEmail(String email);
    
    List<Order> getOrdersByEmail(String email);
    
}