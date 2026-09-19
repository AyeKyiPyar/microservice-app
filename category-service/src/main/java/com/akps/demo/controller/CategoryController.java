package com.akps.demo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.akps.demo.request.CategoryRequest;
import com.akps.demo.response.CategoryResponse;
import com.akps.demo.service.CategoryService;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@Tag(name = "Category API", description = "CRUD operations for categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // =========================
    // CREATE CATEGORY
    // =========================
    @PostMapping
    @Operation(summary = "Create category", description = "Add a new category")
    public ResponseEntity<CategoryResponse> createCategory(@RequestBody CategoryRequest request) {

        CategoryResponse savedCategory = categoryService.save(request);
        return new ResponseEntity<>(savedCategory, HttpStatus.CREATED);
    }

    // =========================
    // GET ALL CATEGORIES
    // =========================
    @GetMapping
    @Operation(summary = "Get all categories", description = "Retrieve list of all categories")
    public ResponseEntity<List<CategoryResponse>> getAllCategories() {

        List<CategoryResponse> categories = categoryService.findAll();
        return ResponseEntity.ok(categories);
    }

    // =========================
    // GET CATEGORY BY ID
    // =========================
    @GetMapping("/{id}")
    @Operation(summary = "Get category by ID", description = "Retrieve category details using ID")
    public ResponseEntity<CategoryResponse> getCategoryById(@PathVariable Integer id) {

        CategoryResponse category = categoryService.findById(id);
        return ResponseEntity.ok(category);
    }

    // =========================
    // UPDATE CATEGORY
    // =========================
    @PutMapping("/{id}")
    @Operation(summary = "Update category", description = "Update existing category by ID")
    public ResponseEntity<CategoryResponse> updateCategory(
            @PathVariable Integer id,
            @RequestBody CategoryRequest request) {

        CategoryResponse updatedCategory = categoryService.update(id, request);
        return ResponseEntity.ok(updatedCategory);
    }

    // =========================
    // DELETE CATEGORY
    // =========================
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete category", description = "Delete category by ID")
    public ResponseEntity<Void> deleteCategory(@PathVariable Integer id) {

        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
