package com.quizportal.controller;

import com.quizportal.dto.*;
import com.quizportal.service.TestService;
import com.quizportal.service.TestAttemptService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {
    
    @Autowired
    private TestService testService;
    
    @Autowired
    private TestAttemptService testAttemptService;
    
    @GetMapping("/tests")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<TestResponse>> getActiveTests() {
        List<TestResponse> tests = testService.getActiveTests();
        return ResponseEntity.ok(tests);
    }
    
    @GetMapping("/tests/{testId}/questions")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<QuestionResponse>> getTestQuestions(@PathVariable Long testId) {
        List<QuestionResponse> questions = testService.getQuestionsByTestId(testId, false);
        return ResponseEntity.ok(questions);
    }
    
    @PostMapping("/tests/submit")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<ResultResponse> submitTest(@Valid @RequestBody SubmitTestRequest request) {
        ResultResponse result = testService.submitTest(request);
        return ResponseEntity.ok(result);
    }
    
    @GetMapping("/results")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<ResultResponse>> getMyResults() {
        List<ResultResponse> results = testService.getUserResults();
        return ResponseEntity.ok(results);
    }
    
    @GetMapping("/results/{resultId}/detailed")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<DetailedResultResponse> getDetailedResult(@PathVariable Long resultId) {
        DetailedResultResponse detailedResult = testService.getDetailedResult(resultId);
        return ResponseEntity.ok(detailedResult);
    }
    
    @GetMapping("/stats")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<UserStatsResponse> getUserStats() {
        UserStatsResponse stats = testAttemptService.getUserStats();
        return ResponseEntity.ok(stats);
    }
    
    @GetMapping("/recent-attempts")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<RecentAttemptResponse>> getRecentAttempts() {
        List<RecentAttemptResponse> attempts = testAttemptService.getRecentAttempts();
        return ResponseEntity.ok(attempts);
    }
    
    @GetMapping("/questions")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<QuestionResponse>> getQuestionsByTopic(@RequestParam String topic) {
        List<QuestionResponse> questions = testService.getQuestionsByTopic(topic);
        return ResponseEntity.ok(questions);
    }
    
    @GetMapping("/questions/random")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<QuestionResponse>> getRandomQuestions(
            @RequestParam String topic, 
            @RequestParam(defaultValue = "5") int count) {
        List<QuestionResponse> questions = testService.getRandomQuestionsByTopic(topic, count);
        return ResponseEntity.ok(questions);
    }
}
