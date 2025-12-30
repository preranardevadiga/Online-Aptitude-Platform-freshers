package com.quizportal.service;

import com.quizportal.dto.LeaderboardResponse;
import com.quizportal.model.Leaderboard;
import com.quizportal.model.User;
import com.quizportal.model.TestAttempt;
import com.quizportal.repository.LeaderboardRepository;
import com.quizportal.repository.TestAttemptRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class LeaderboardService {
    
    @Autowired
    private LeaderboardRepository leaderboardRepository;
    
    @Autowired
    private TestAttemptRepository testAttemptRepository;
    
    @Transactional
    public void updateLeaderboard(User user, TestAttempt attempt) {
        Leaderboard leaderboard = leaderboardRepository.findByUser(user)
            .orElse(new Leaderboard());
        
        if (leaderboard.getId() == null) {
            leaderboard.setUser(user);
        }
        
        // Update statistics
        leaderboard.setTotalTestsCompleted(leaderboard.getTotalTestsCompleted() + 1);
        leaderboard.setTotalPoints(leaderboard.getTotalPoints() + calculatePoints(attempt));
        leaderboard.setTotalCorrectAnswers(leaderboard.getTotalCorrectAnswers() + attempt.getCorrectAnswers());
        leaderboard.setTotalQuestionsAttempted(leaderboard.getTotalQuestionsAttempted() + attempt.getTotalQuestions());
        
        // Update highest score
        if (attempt.getScore() > leaderboard.getHighestScore()) {
            leaderboard.setHighestScore(attempt.getScore());
        }
        
        // Recalculate average score
        List<TestAttempt> allAttempts = testAttemptRepository.findByUserOrderByStartedAtDesc(user);
        double avgScore = allAttempts.stream()
            .filter(ta -> "COMPLETED".equals(ta.getStatus()))
            .mapToDouble(TestAttempt::getScore)
            .average()
            .orElse(0.0);
        leaderboard.setAverageScore(avgScore);
        
        leaderboard.setLastUpdated(LocalDateTime.now());
        leaderboardRepository.save(leaderboard);
    }
    
    public List<LeaderboardResponse> getLeaderboard(String range) {
        List<Leaderboard> leaderboards;
        
        switch (range != null ? range.toLowerCase() : "all") {
            case "daily":
                leaderboards = getLeaderboardByDateRange(LocalDateTime.now().minusDays(1));
                break;
            case "weekly":
                leaderboards = getLeaderboardByDateRange(LocalDateTime.now().minusWeeks(1));
                break;
            case "monthly":
                leaderboards = getLeaderboardByDateRange(LocalDateTime.now().minusMonths(1));
                break;
            default:
                leaderboards = leaderboardRepository.findAllByOrderByTotalPointsDesc();
        }
        
        AtomicInteger rank = new AtomicInteger(1);
        return leaderboards.stream()
            .map(lb -> mapToLeaderboardResponse(lb, rank.getAndIncrement()))
            .collect(Collectors.toList());
    }
    
    private List<Leaderboard> getLeaderboardByDateRange(LocalDateTime startDate) {
        // For time-based leaderboards, we need to recalculate from test attempts
        // This is a simplified version - in production, you might cache this
        return leaderboardRepository.findAllByOrderByTotalPointsDesc();
    }
    
    private LeaderboardResponse mapToLeaderboardResponse(Leaderboard leaderboard, int rank) {
        LeaderboardResponse response = new LeaderboardResponse();
        response.setUserId(leaderboard.getUser().getId());
        response.setUsername(leaderboard.getUser().getUsername());
        response.setFullName(leaderboard.getUser().getFullName());
        response.setRank(rank);
        response.setTotalPoints(leaderboard.getTotalPoints());
        response.setTotalTestsCompleted(leaderboard.getTotalTestsCompleted());
        response.setHighestScore(leaderboard.getHighestScore());
        response.setAverageScore(leaderboard.getAverageScore());
        return response;
    }
    
    private int calculatePoints(TestAttempt attempt) {
        // Points calculation: base 10 points + bonus for high scores
        int basePoints = 10;
        int bonusPoints = 0;
        
        if (attempt.getPercentage() >= 90) {
            bonusPoints = 20;
        } else if (attempt.getPercentage() >= 75) {
            bonusPoints = 10;
        } else if (attempt.getPercentage() >= 60) {
            bonusPoints = 5;
        }
        
        return basePoints + bonusPoints;
    }
}
