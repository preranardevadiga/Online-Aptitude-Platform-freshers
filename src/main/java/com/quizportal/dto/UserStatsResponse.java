package com.quizportal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserStatsResponse {
    private Integer totalTestsTaken;
    private Double averageScore;
    private Double hoursPracticed;
    private Integer correctAnswers;
    private Integer totalQuestions;
}
