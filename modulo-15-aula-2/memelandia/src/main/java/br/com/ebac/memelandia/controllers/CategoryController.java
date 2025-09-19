package com.example.category.controller;

import com.example.category.model.Category;
import com.example.category.repository.CategoryRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    private final CategoryRepository repo;

    public CategoryController(CategoryRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Category create(@RequestBody Category category) {
        return repo.save(category);
    }

    @GetMapping
    public List<Category> list() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Category get(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }
}
