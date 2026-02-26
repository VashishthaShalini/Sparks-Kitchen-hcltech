package com.foodapp.backend.dto;

public class FoodDTO {

    private Long id;
    private String name;
    private double price;
    private String description;
    private Long categoryId;
    private String categoryName;

    // 🔹 Default Constructor
    public FoodDTO() {
    }

    // 🔹 Constructor for GET Response
    public FoodDTO(Long id, String name, double price,
            String description, Long categoryId,
            String categoryName) {
 this.id = id;
 this.name = name;
 this.price = price;
 this.description = description;
 this.categoryId = categoryId;
 this.categoryName = categoryName;
}


    // -------- Getters --------

    public Long getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getDescription() { return description; }
    public Long getCategoryId() { return categoryId; }
    public String getCategoryName() { return categoryName; }

    // -------- Setters --------

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }
    public void setDescription(String description) { this.description = description; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
}

