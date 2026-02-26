package com.foodapp.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.foodapp.backend.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
