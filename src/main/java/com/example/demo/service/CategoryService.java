package com.example.demo.service;

import com.example.demo.model.Category;
import com.example.demo.repository.CategoryRepository;
import org.springframework.data.repository.core.RepositoryCreationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Optional<Category> getCategoryById(Long id) {
        return categoryRepository.findById(id);
    }

    public Category addCategory(Category category) {
        String name = category.getName().trim();

        Optional<Category> existing = categoryRepository.findByNameIgnoreCase(name);

        if (existing.isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Category already exists with name: " + name
            );
        }



        category.setName(name);
        return categoryRepository.save(category);
    }

    public Category updateCategory(Long id, Category newCategory) {
        Optional<Category> categoryOptional = getCategoryById(id);

        if (categoryOptional.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "category doesn't exist"
            );
        }

        String newName = newCategory.getName().trim();

        Optional<Category> existingByName = categoryRepository.findByNameIgnoreCase(newName);

        if (existingByName.isPresent() && !existingByName.get().getId().equals(id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "category name already exists"
            );
        }

        Category category = categoryOptional.get();
        category.setName(newName);

        return categoryRepository.save(category);
    }

    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
}