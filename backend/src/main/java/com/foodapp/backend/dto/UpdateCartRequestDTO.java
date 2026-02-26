package com.foodapp.backend.dto;

public class UpdateCartRequestDTO {

    private Long userId;
    private Long foodId;
    private int quantity;

    // Default Constructor
    public UpdateCartRequestDTO() {
    }

    // Parameterized Constructor
    public UpdateCartRequestDTO(Long userId, Long foodId, int quantity) {
        this.userId = userId;
        this.foodId = foodId;
        this.quantity = quantity;
    }

    // Getters

    public Long getUserId() {
        return userId;
    }

    public Long getFoodId() {
        return foodId;
    }

    public int getQuantity() {
        return quantity;
    }

    // Setters

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setFoodId(Long foodId) {
        this.foodId = foodId;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

