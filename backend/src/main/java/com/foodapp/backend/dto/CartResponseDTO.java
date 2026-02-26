package com.foodapp.backend.dto;

import java.util.List;

public class CartResponseDTO {

    private List<CartItemResponseDTO> items;
    private double totalAmount;

    public CartResponseDTO(List<CartItemResponseDTO> items, double totalAmount) {
        this.items = items;
        this.totalAmount = totalAmount;
    }

    public List<CartItemResponseDTO> getItems() { return items; }
    public double getTotalAmount() { return totalAmount; }
}
