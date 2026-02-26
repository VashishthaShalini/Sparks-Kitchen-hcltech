package com.foodapp.backend.controller;
import com.foodapp.backend.dto.FoodDTO;
import com.foodapp.backend.service.FoodService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/foods")
@CrossOrigin(origins = "*") // React ke liye useful
public class FoodController {

    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    // ✅ GET All Foods (DTO Based)
    @GetMapping
    public List<FoodDTO> getAllFoods() {
        return foodService.getAllFoods();
    }

    // ✅ POST Food (Entity Based – temporary)
    @PostMapping
    public FoodDTO createFood(@RequestBody FoodDTO dto) {
        return foodService.saveFood(dto);
    }

}
