package com.quizportal.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "badges")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Badge {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 100)
    private String name;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(length = 50)
    private String icon;
    
    @Column(name = "criteria_type", nullable = false, length = 50)
    private String criteriaType; // TESTS_COMPLETED, HIGH_SCORE_COUNT, PERFECT_SCORE, etc.
    
    @Column(name = "criteria_value", nullable = false)
    private Integer criteriaValue;
    
    @Column(nullable = false)
    private Integer points = 0;
    
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}
