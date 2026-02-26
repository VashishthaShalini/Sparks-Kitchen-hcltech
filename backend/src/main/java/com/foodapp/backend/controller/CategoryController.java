package com.foodapp.backend.controller;
import com.foodapp.backend.dto.CategoryDTO;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.foodapp.backend.model.Category;
import com.foodapp.backend.service.CategoryService;

@RestController
@CrossOrigin
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    
    @PostMapping
    public Category createCategory(@RequestBody Category category) {
        return categoryService.saveCategory(category);
    }

    @GetMapping
    public List<CategoryDTO> getAllCategories() {
        return categoryService.getAllCategories();
    }

}
