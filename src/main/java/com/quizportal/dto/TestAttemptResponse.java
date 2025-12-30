package com.quizportal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TestAttemptResponse {
    private Long id;
    private Long testId;
    private String testTitle;
    private String categoryName;
    private Integer attemptNumber;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private Integer timeTakenSeconds;
    private Double score;
    private Integer totalQuestions;
    private Integer correctAnswers;
    private Double percentage;
    private Double accuracy;
    private String status;
}
