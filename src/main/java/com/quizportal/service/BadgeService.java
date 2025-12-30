package com.quizportal.service;

import com.quizportal.dto.BadgeResponse;
import com.quizportal.model.Badge;
import com.quizportal.model.User;
import com.quizportal.model.UserBadge;
import com.quizportal.repository.BadgeRepository;
import com.quizportal.repository.UserBadgeRepository;
import com.quizportal.repository.TestAttemptRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BadgeService {
    
    @Autowired
    private BadgeRepository badgeRepository;
    
    @Autowired
    private UserBadgeRepository userBadgeRepository;
    
    @Autowired
    private TestAttemptRepository testAttemptRepository;
    
    public List<BadgeResponse> getUserBadges(User user) {
        List<UserBadge> userBadges = userBadgeRepository.findByUserOrderByEarnedAtDesc(user);
        List<Badge> allBadges = badgeRepository.findAll();
        
        return allBadges.stream()
            .map(badge -> {
                BadgeResponse response = new BadgeResponse();
                response.setId(badge.getId());
                response.setName(badge.getName());
                response.setDescription(badge.getDescription());
                response.setIcon(badge.getIcon());
                response.setPoints(badge.getPoints());
                
                UserBadge userBadge = userBadges.stream()
                    .filter(ub -> ub.getBadge().getId().equals(badge.getId()))
                    .findFirst()
                    .orElse(null);
                
                if (userBadge != null) {
                    response.setEarned(true);
                    response.setEarnedAt(userBadge.getEarnedAt());
                } else {
                    response.setEarned(false);
                }
                
                return response;
            })
            .collect(Collectors.toList());
    }
    
    @Transactional
    public List<Badge> evaluateAndAwardBadges(User user) {
        List<Badge> newlyAwardedBadges = new ArrayList<>();
        List<Badge> allBadges = badgeRepository.findAll();
        
        for (Badge badge : allBadges) {
            // Check if user already has this badge
            if (userBadgeRepository.existsByUserAndBadge(user, badge)) {
                continue;
            }
            
            // Evaluate criteria
            boolean shouldAward = evaluateBadgeCriteria(user, badge);
            
            if (shouldAward) {
                UserBadge userBadge = new UserBadge();
                userBadge.setUser(user);
                userBadge.setBadge(badge);
                userBadgeRepository.save(userBadge);
                newlyAwardedBadges.add(badge);
            }
        }
        
        return newlyAwardedBadges;
    }
    
    private boolean evaluateBadgeCriteria(User user, Badge badge) {
        switch (badge.getCriteriaType()) {
            case "TESTS_COMPLETED":
                Long completedTests = testAttemptRepository.countCompletedByUser(user);
                return completedTests >= badge.getCriteriaValue();
                
            case "HIGH_SCORE_COUNT":
                Long highScores = testAttemptRepository.countHighScoresByUser(user, 90.0);
                return highScores >= badge.getCriteriaValue();
                
            case "PERFECT_SCORE":
                Long perfectScores = testAttemptRepository.countHighScoresByUser(user, 100.0);
                return perfectScores >= badge.getCriteriaValue();
                
            default:
                return false;
        }
    }
}
