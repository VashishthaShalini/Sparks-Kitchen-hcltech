package com.foodapp.backend.dto;

public class CartItemResponseDTO {

    private String foodName;
    private double price;
    private int quantity;
    private double subTotal;

    public CartItemResponseDTO(String foodName, double price, int quantity, double subTotal) {
        this.foodName = foodName;
        this.price = price;
        this.quantity = quantity;
        this.subTotal = subTotal;
    }

    public String getFoodName() { return foodName; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public double getSubTotal() { return subTotal; }
}
