package com.quizportal.controller;

import com.quizportal.dto.*;
import com.quizportal.service.TestService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:3000")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    
    @Autowired
    private TestService testService;
    
    @PostMapping("/tests")
    public ResponseEntity<TestResponse> createTest(@Valid @RequestBody TestRequest request) {
        TestResponse response = testService.createTest(request);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/questions")
    public ResponseEntity<QuestionResponse> addQuestion(@Valid @RequestBody QuestionRequest request) {
        QuestionResponse response = testService.addQuestion(request);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/tests")
    public ResponseEntity<List<TestResponse>> getAllTests() {
        List<TestResponse> tests = testService.getAllTests();
        return ResponseEntity.ok(tests);
    }
    
    @GetMapping("/tests/{testId}/questions")
    public ResponseEntity<List<QuestionResponse>> getQuestions(@PathVariable Long testId) {
        List<QuestionResponse> questions = testService.getQuestionsByTestId(testId, true);
        return ResponseEntity.ok(questions);
    }
    
    @GetMapping("/results")
    public ResponseEntity<List<ResultResponse>> getAllResults() {
        List<ResultResponse> results = testService.getAllResults();
        return ResponseEntity.ok(results);
    }
}
