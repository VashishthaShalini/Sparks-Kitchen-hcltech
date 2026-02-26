package com.foodapp.backend.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String foodName;
    private Double price;
    private Integer quantity;
    private Double subTotal;

    @ManyToOne
    @JoinColumn(name = "order_id")
    @JsonIgnore
    private Order order;

    // Getters & Setters

    public Long getId() { return id; }
    public String getFoodName() { return foodName; }
    public Double getPrice() { return price; }
    public Integer getQuantity() { return quantity; }
    public Double getSubTotal() { return subTotal; }
    public Order getOrder() { return order; }

    public void setId(Long id) { this.id = id; }
    public void setFoodName(String foodName) { this.foodName = foodName; }
    public void setPrice(Double price) { this.price = price; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public void setSubTotal(Double subTotal) { this.subTotal = subTotal; }
    public void setOrder(Order order) { this.order = order; }
}