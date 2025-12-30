package com.quizportal.service;

import com.quizportal.dto.CategoryResponse;
import com.quizportal.dto.CategoryTestsResponse;
import com.quizportal.dto.TestResponse;
import com.quizportal.model.Category;
import com.quizportal.model.Test;
import com.quizportal.repository.CategoryRepository;
import com.quizportal.repository.TestRepository;
import com.quizportal.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryService {
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    @Autowired
    private TestRepository testRepository;
    
    @Autowired
    private QuestionRepository questionRepository;
    
    @Autowired
    private TestService testService;
    
    public List<CategoryResponse> getAllActiveCategories() {
        List<Category> categories = categoryRepository.findByActiveOrderByDisplayOrderAsc(true);
        return categories.stream()
            .map(this::mapToCategoryResponse)
            .collect(Collectors.toList());
    }
    
    public List<CategoryResponse> getAllCategories() {
        List<Category> categories = categoryRepository.findAllByOrderByDisplayOrderAsc();
        return categories.stream()
            .map(this::mapToCategoryResponse)
            .collect(Collectors.toList());
    }
    
    public CategoryResponse getCategoryById(Long id) {
        Category category = categoryRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Category not found"));
        return mapToCategoryResponse(category);
    }
    
    public CategoryTestsResponse getCategoryWithTests(Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
            .orElseThrow(() -> new RuntimeException("Category not found"));
        
        List<Test> tests = testRepository.findByCategoryAndActiveOrderByCreatedAtDesc(category, true);
        List<TestResponse> testResponses = tests.stream()
            .map(testService::mapToTestResponse)
            .collect(Collectors.toList());
        
        return new CategoryTestsResponse(mapToCategoryResponse(category), testResponses);
    }
    
    private CategoryResponse mapToCategoryResponse(Category category) {
        CategoryResponse response = new CategoryResponse();
        response.setId(category.getId());
        response.setName(category.getName());
        response.setDescription(category.getDescription());
        response.setIcon(category.getIcon());
        response.setDisplayOrder(category.getDisplayOrder());
        
        // Count tests and questions for this category
        int testCount = testRepository.countByCategoryAndActive(category, true);
        int questionCount = questionRepository.countByCategoryId(category.getId());
        
        response.setTestCount(testCount);
        response.setQuestionCount(questionCount);
        
        return response;
    }
}
