package com.foodapp.backend.service;

import com.foodapp.backend.exception.ResourceNotFoundException;
import com.foodapp.backend.model.*;
import com.foodapp.backend.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderServiceImpl(CartRepository cartRepository,
                            OrderRepository orderRepository,
                            UserRepository userRepository) {
        this.cartRepository = cartRepository;
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Order placeOrder(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Cart cart = cartRepository.findByUser_Id(userId);

        if (cart == null || cart.getItems().isEmpty()) {
            throw new ResourceNotFoundException("Cart is empty");
        }

        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PLACED);

        double total = 0.0;

        for (CartItem cartItem : cart.getItems()) {

            OrderItem orderItem = new OrderItem();
            orderItem.setFoodName(cartItem.getFood().getName());
            orderItem.setPrice(cartItem.getFood().getPrice());
            orderItem.setQuantity(cartItem.getQuantity());

            double subTotal = cartItem.getQuantity() * cartItem.getFood().getPrice();
            orderItem.setSubTotal(subTotal);

            orderItem.setOrder(order);
            order.getItems().add(orderItem);

            total += subTotal;
        }

        order.setTotalAmount(total);

        Order savedOrder = orderRepository.save(order);

        // 🔥 Clear Cart After Order
        cart.getItems().clear();
        cartRepository.save(cart);

        return savedOrder;
    }
    
    @Override
    public List<Order> getOrdersByUserId(Long userId) {

        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found");
        }

        return orderRepository.findByUser_IdOrderByOrderDateDesc(userId);
    }
    
    @Override
    public Order placeOrderByEmail(String email) {

        User user = userRepository.findByEmail(email);

        if (user == null)
            throw new RuntimeException("User not found");

        return placeOrder(user.getId());
    }
    
    @Override
    public List<Order> getOrdersByEmail(String email) {

        User user = userRepository.findByEmail(email);

        if (user == null)
            throw new RuntimeException("User not found");

        return orderRepository.findByUser_IdOrderByOrderDateDesc(user.getId());
    }
}