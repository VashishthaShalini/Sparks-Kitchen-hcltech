package com.foodapp.backend.repository;

import com.foodapp.backend.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUser_IdOrderByOrderDateDesc(Long userId);
}