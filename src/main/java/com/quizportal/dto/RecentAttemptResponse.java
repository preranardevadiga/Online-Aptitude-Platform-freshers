package com.quizportal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecentAttemptResponse {
    private Long id;
    private String testTitle;
    private String categoryName;
    private Double percentage;
    private Integer correctAnswers;
    private Integer totalQuestions;
    private LocalDateTime completedAt;
    private Long resultId;
}
