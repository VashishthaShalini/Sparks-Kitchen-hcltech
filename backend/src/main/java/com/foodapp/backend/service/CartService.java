package com.foodapp.backend.service;

import com.foodapp.backend.dto.AddToCartDTO;
import com.foodapp.backend.dto.CartResponseDTO;
import com.foodapp.backend.dto.UpdateCartRequestDTO;
import com.foodapp.backend.model.Cart;

public interface CartService {

    Cart addToCart(AddToCartDTO dto);

    CartResponseDTO getCartByUserId(Long userId);

    CartResponseDTO updateCart(UpdateCartRequestDTO request);
    
    CartResponseDTO removeItem(Long userId, Long foodId);
    
    CartResponseDTO getCartByEmail(String email);
}
