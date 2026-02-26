package com.foodapp.backend.service;

import com.foodapp.backend.dto.*;
import com.foodapp.backend.exception.ResourceNotFoundException;
import com.foodapp.backend.model.*;
import com.foodapp.backend.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    private final UserRepository userRepository;
    private final FoodRepository foodRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;

    public CartServiceImpl(UserRepository userRepository,
                           FoodRepository foodRepository,
                           CartRepository cartRepository,
                           CartItemRepository cartItemRepository) {
        this.userRepository = userRepository;
        this.foodRepository = foodRepository;
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
    }

    // ================= ADD TO CART =================
    @Override
    public Cart addToCart(AddToCartDTO dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Food food = foodRepository.findById(dto.getFoodId())
                .orElseThrow(() -> new ResourceNotFoundException("Food not found"));

        Cart cart = cartRepository.findByUser_Id(user.getId());

        if (cart == null) {
            cart = new Cart();
            cart.setUser(user);
            user.setCart(cart);
        }

        if (cart.getItems() == null) {
            cart.setItems(new java.util.ArrayList<>());
        }

        CartItem existingItem = cart.getItems().stream()
                .filter(item -> item.getFood().getId().equals(dto.getFoodId()))
                .findFirst()
                .orElse(null);

        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + dto.getQuantity());
        } else {
            CartItem cartItem = new CartItem();
            cartItem.setFood(food);
            cartItem.setQuantity(dto.getQuantity());
            cartItem.setCart(cart);
            cart.getItems().add(cartItem);
        }

        return cartRepository.save(cart);
    }

    // ================= GET CART =================
    @Override
    public CartResponseDTO getCartByUserId(Long userId) {

        Cart cart = cartRepository.findByUser_Id(userId);

        if (cart == null || cart.getItems().isEmpty()) {
            return new CartResponseDTO(List.of(), 0.0);
        }

        List<CartItemResponseDTO> itemDTOs = cart.getItems().stream()
                .map(item -> {
                    double subTotal = item.getQuantity() * item.getFood().getPrice();

                    return new CartItemResponseDTO(
                            item.getFood().getName(),
                            item.getFood().getPrice(),
                            item.getQuantity(),
                            subTotal
                    );
                })
                .toList();

        double total = itemDTOs.stream()
                .mapToDouble(CartItemResponseDTO::getSubTotal)
                .sum();

        return new CartResponseDTO(itemDTOs, total);
    }

    // ================= UPDATE CART =================
    @Override
    public CartResponseDTO updateCart(UpdateCartRequestDTO request) {

        if (request.getQuantity() < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }

        Cart cart = cartRepository.findByUser_Id(request.getUserId());

        if (cart == null) {
            throw new ResourceNotFoundException("Cart not found");
        }

        CartItem item = cart.getItems().stream()
                .filter(i -> i.getFood().getId().equals(request.getFoodId()))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException("Item not found in cart"));

        // 🔥 If quantity = 0 → remove item
        if (request.getQuantity() == 0) {
            cart.getItems().remove(item);
        } else {
            item.setQuantity(request.getQuantity());
        }

        cartRepository.save(cart);

        return getCartByUserId(request.getUserId());
    }
    
    
    @Override
    public CartResponseDTO removeItem(Long userId, Long foodId) {

        Cart cart = cartRepository.findByUser_Id(userId);

        if (cart == null) {
            throw new ResourceNotFoundException("Cart not found");
        }

        if (cart.getItems() == null || cart.getItems().isEmpty()) {
            throw new ResourceNotFoundException("Cart is already empty");
        }

        CartItem itemToRemove = cart.getItems().stream()
                .filter(item -> item.getFood().getId().equals(foodId))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException("Item not found in cart"));

        cart.getItems().remove(itemToRemove);

        cartRepository.save(cart);

        return getCartByUserId(userId);
    }
    
    @Override
    public CartResponseDTO getCartByEmail(String email) {

        User user = userRepository.findByEmail(email);

        if (user == null)
            throw new RuntimeException("User not found");

        return getCartByUserId(user.getId());
    }
}