package com.quizportal.controller;

import com.quizportal.dto.CategoryResponse;
import com.quizportal.dto.CategoryTestsResponse;
import com.quizportal.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "http://localhost:3000")
public class CategoryController {
    
    @Autowired
    private CategoryService categoryService;
    
    @GetMapping
    public ResponseEntity<List<CategoryResponse>> getAllCategories() {
        List<CategoryResponse> categories = categoryService.getAllActiveCategories();
        return ResponseEntity.ok(categories);
    }
    
    @GetMapping("/{categoryId}/tests")
    public ResponseEntity<CategoryTestsResponse> getCategoryTests(@PathVariable Long categoryId) {
        CategoryTestsResponse response = categoryService.getCategoryWithTests(categoryId);
        return ResponseEntity.ok(response);
    }
}
