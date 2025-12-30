package com.quizportal.service;

import com.quizportal.dto.RecentAttemptResponse;
import com.quizportal.dto.TestAttemptResponse;
import com.quizportal.dto.UserStatsResponse;
import com.quizportal.model.TestAttempt;
import com.quizportal.model.User;
import com.quizportal.model.Test;
import com.quizportal.model.Result;
import com.quizportal.repository.TestAttemptRepository;
import com.quizportal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TestAttemptService {
    
    @Autowired
    private TestAttemptRepository testAttemptRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Transactional
    public TestAttempt createAttempt(User user, Test test) {
        // Get attempt number
        List<TestAttempt> previousAttempts = testAttemptRepository.findByUserAndTestOrderByAttemptNumberDesc(user, test);
        int attemptNumber = previousAttempts.isEmpty() ? 1 : previousAttempts.get(0).getAttemptNumber() + 1;
        
        TestAttempt attempt = new TestAttempt();
        attempt.setUser(user);
        attempt.setTest(test);
        attempt.setAttemptNumber(attemptNumber);
        attempt.setStartedAt(LocalDateTime.now());
        attempt.setStatus("IN_PROGRESS");
        attempt.setTotalQuestions(test.getQuestions().size());
        
        return testAttemptRepository.save(attempt);
    }
    
    @Transactional
    public TestAttempt completeAttempt(TestAttempt attempt, Result result, Integer timeTakenSeconds, Boolean autoSubmitted) {
        attempt.setCompletedAt(LocalDateTime.now());
        attempt.setStatus("COMPLETED");
        attempt.setResult(result);
        attempt.setTimeTakenSeconds(timeTakenSeconds != null ? timeTakenSeconds : 0);
        attempt.setScore(result.getScore());
        attempt.setCorrectAnswers(result.getCorrectAnswers());
        attempt.setPercentage(result.getPercentage());
        
        return testAttemptRepository.save(attempt);
    }
    
    public List<TestAttemptResponse> getUserHistory(User user) {
        List<TestAttempt> attempts = testAttemptRepository.findByUserOrderByStartedAtDesc(user);
        return attempts.stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }
    
    public List<TestAttemptResponse> getUserHistoryByDateRange(Long userId, LocalDateTime startDate) {
        List<TestAttempt> attempts = testAttemptRepository.findByUserIdAndDateRange(userId, startDate);
        return attempts.stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }
    
    public UserStatsResponse getUserStats() {
        User currentUser = getCurrentUser();
        List<TestAttempt> completedAttempts = testAttemptRepository.findByUserAndStatusOrderByCompletedAtDesc(currentUser, "COMPLETED");
        
        UserStatsResponse stats = new UserStatsResponse();
        stats.setTotalTestsTaken(completedAttempts.size());
        
        if (!completedAttempts.isEmpty()) {
            double avgScore = completedAttempts.stream()
                .mapToDouble(TestAttempt::getPercentage)
                .average()
                .orElse(0.0);
            stats.setAverageScore(Math.round(avgScore * 100.0) / 100.0);
            
            int totalSeconds = completedAttempts.stream()
                .mapToInt(TestAttempt::getTimeTakenSeconds)
                .sum();
            double hours = totalSeconds / 3600.0;
            stats.setHoursPracticed(Math.round(hours * 10.0) / 10.0);
            
            int correctAnswers = completedAttempts.stream()
                .mapToInt(TestAttempt::getCorrectAnswers)
                .sum();
            stats.setCorrectAnswers(correctAnswers);
            
            int totalQuestions = completedAttempts.stream()
                .mapToInt(TestAttempt::getTotalQuestions)
                .sum();
            stats.setTotalQuestions(totalQuestions);
        } else {
            stats.setAverageScore(0.0);
            stats.setHoursPracticed(0.0);
            stats.setCorrectAnswers(0);
            stats.setTotalQuestions(0);
        }
        
        return stats;
    }
    
    public List<RecentAttemptResponse> getRecentAttempts() {
        User currentUser = getCurrentUser();
        List<TestAttempt> attempts = testAttemptRepository.findTop10ByUserAndStatusOrderByCompletedAtDesc(currentUser, "COMPLETED");
        
        return attempts.stream()
            .map(this::mapToRecentAttemptResponse)
            .collect(Collectors.toList());
    }
    
    private TestAttemptResponse mapToResponse(TestAttempt attempt) {
        TestAttemptResponse response = new TestAttemptResponse();
        response.setId(attempt.getId());
        response.setTestId(attempt.getTest().getId());
        response.setTestTitle(attempt.getTest().getTitle());
        response.setCategoryName(attempt.getTest().getCategory() != null ? 
            attempt.getTest().getCategory().getName() : "General");
        response.setAttemptNumber(attempt.getAttemptNumber());
        response.setStartedAt(attempt.getStartedAt());
        response.setCompletedAt(attempt.getCompletedAt());
        response.setTimeTakenSeconds(attempt.getTimeTakenSeconds());
        response.setScore(attempt.getScore());
        response.setTotalQuestions(attempt.getTotalQuestions());
        response.setCorrectAnswers(attempt.getCorrectAnswers());
        response.setPercentage(attempt.getPercentage());
        response.setAccuracy(attempt.getPercentage());
        response.setStatus(attempt.getStatus());
        return response;
    }
    
    private RecentAttemptResponse mapToRecentAttemptResponse(TestAttempt attempt) {
        RecentAttemptResponse response = new RecentAttemptResponse();
        response.setId(attempt.getId());
        response.setTestTitle(attempt.getTest().getTitle());
        response.setCategoryName(attempt.getTest().getCategory() != null ? 
            attempt.getTest().getCategory().getName() : "General");
        response.setPercentage(Math.round(attempt.getPercentage() * 100.0) / 100.0);
        response.setCorrectAnswers(attempt.getCorrectAnswers());
        response.setTotalQuestions(attempt.getTotalQuestions());
        response.setCompletedAt(attempt.getCompletedAt());
        response.setResultId(attempt.getResult() != null ? attempt.getResult().getId() : null);
        return response;
    }
    
    private User getCurrentUser() {
        String username = org.springframework.security.core.context.SecurityContextHolder.getContext()
            .getAuthentication().getName();
        return userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
