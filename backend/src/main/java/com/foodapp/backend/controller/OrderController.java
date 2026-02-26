package com.foodapp.backend.controller;

import com.foodapp.backend.model.Order;
import com.foodapp.backend.service.OrderService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/orders")
@CrossOrigin
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/place")
    public Order placeOrder(Authentication authentication) {

        String email = authentication.getName();

        return orderService.placeOrderByEmail(email);
    }
    
    @GetMapping("/me")
    public List<Order> getMyOrders(Authentication authentication) {

        String email = authentication.getName();

        return orderService.getOrdersByEmail(email);
    }
}