package com.quizportal.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "results")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_id", nullable = false)
    private Test test;
    
    @Column(nullable = false)
    private Integer totalQuestions;
    
    @Column(nullable = false)
    private Integer correctAnswers;
    
    @Column(nullable = false)
    private Double percentage;
    
    @Column(nullable = false)
    private LocalDateTime submittedAt = LocalDateTime.now();
    
    @Column(name = "time_taken_seconds")
    private Integer timeTakenSeconds = 0;
    
    @Column(name = "attempt_number")
    private Integer attemptNumber = 1;
    
    @Column(nullable = false)
    private Double score = 0.0;
    
    @Column(nullable = false)
    private Double accuracy = 0.0;
    
    @Column(nullable = false)
    private Boolean completed = true;
    
    @Column(name = "auto_submitted", nullable = false)
    private Boolean autoSubmitted = false;
}
