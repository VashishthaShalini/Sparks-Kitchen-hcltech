package com.foodapp.backend.service;
import com.foodapp.backend.dto.CategoryDTO;

import java.util.List;
import org.springframework.stereotype.Service;
import com.foodapp.backend.model.Category;
import com.foodapp.backend.repository.CategoryRepository;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category saveCategory(Category category) {
        return categoryRepository.save(category);
    }

    public List<CategoryDTO> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();

        return categories.stream()
                .map(cat -> new CategoryDTO(
                        cat.getId(),
                        cat.getName()
                ))
                .toList();
    }

}
