package com.quizportal.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "leaderboard")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Leaderboard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;
    
    @Column(name = "total_points", nullable = false)
    private Integer totalPoints = 0;
    
    @Column(name = "total_tests_completed", nullable = false)
    private Integer totalTestsCompleted = 0;
    
    @Column(name = "highest_score", nullable = false)
    private Double highestScore = 0.0;
    
    @Column(name = "average_score", nullable = false)
    private Double averageScore = 0.0;
    
    @Column(name = "total_correct_answers", nullable = false)
    private Integer totalCorrectAnswers = 0;
    
    @Column(name = "total_questions_attempted", nullable = false)
    private Integer totalQuestionsAttempted = 0;
    
    @Column(name = "current_streak", nullable = false)
    private Integer currentStreak = 0;
    
    @Column(name = "last_updated", nullable = false)
    private LocalDateTime lastUpdated = LocalDateTime.now();
}
