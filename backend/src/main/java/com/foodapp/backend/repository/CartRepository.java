package com.foodapp.backend.repository;

import com.foodapp.backend.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CartRepository extends JpaRepository<Cart, Long> {

	Cart findByUser_Id(Long userId);

}

