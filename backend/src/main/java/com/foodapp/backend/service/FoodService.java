package com.foodapp.backend.service;

import com.foodapp.backend.dto.FoodDTO;
import com.foodapp.backend.model.Category;
import com.foodapp.backend.model.Food;
import com.foodapp.backend.repository.CategoryRepository;
import com.foodapp.backend.repository.FoodRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodService {

    private final FoodRepository foodRepository;
    private final CategoryRepository categoryRepository;

    public FoodService(FoodRepository foodRepository,
                       CategoryRepository categoryRepository) {
        this.foodRepository = foodRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<FoodDTO> getAllFoods() {
        return foodRepository.findAll()
                .stream()
                .map(food -> new FoodDTO(
                        food.getId(),
                        food.getName(),
                        food.getPrice(),
                        food.getDescription(),
                        food.getCategory() != null ? food.getCategory().getId() : null,
                        food.getCategory() != null ? food.getCategory().getName() : null
                ))

                .toList();
    }

    public FoodDTO saveFood(FoodDTO dto) {

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Food food = new Food();
        food.setName(dto.getName());
        food.setPrice(dto.getPrice());
        food.setDescription(dto.getDescription());
        food.setCategory(category);

        Food savedFood = foodRepository.save(food);

        return new FoodDTO(
                savedFood.getId(),
                savedFood.getName(),
                savedFood.getPrice(),
                savedFood.getDescription(),
                savedFood.getCategory().getId(),
                savedFood.getCategory().getName()
        );

    }
}
