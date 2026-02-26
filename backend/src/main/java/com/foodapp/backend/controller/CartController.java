package com.foodapp.backend.controller;

import com.foodapp.backend.dto.AddToCartDTO;
import com.foodapp.backend.dto.CartResponseDTO;
import com.foodapp.backend.dto.UpdateCartRequestDTO;
import com.foodapp.backend.model.Cart;
import com.foodapp.backend.service.CartService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;


@RestController
@RequestMapping("/cart")
@CrossOrigin
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add")
    public Cart addToCart(@RequestBody AddToCartDTO dto) {
        return cartService.addToCart(dto);
    }
    
    @GetMapping("/me")
    public CartResponseDTO getMyCart(Authentication authentication) {

        String email = authentication.getName();

        return cartService.getCartByEmail(email);
    }
    
    @PutMapping("/update")
    public ResponseEntity<CartResponseDTO> updateCart(
            @RequestBody UpdateCartRequestDTO request) {

        return ResponseEntity.ok(cartService.updateCart(request));
    }
    
    @DeleteMapping("/remove")
    public ResponseEntity<CartResponseDTO> removeItem(
            @RequestParam Long userId,
            @RequestParam Long foodId) {

        return ResponseEntity.ok(
                cartService.removeItem(userId, foodId)
        );
    }


}
