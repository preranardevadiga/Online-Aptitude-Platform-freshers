package com.quizportal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResultResponse {
    private Long id;
    private String testName;
    private String userName;
    private Integer totalQuestions;
    private Integer correctAnswers;
    private Double percentage;
    private LocalDateTime submittedAt;
    private Integer timeTakenSeconds;
    private Integer attemptNumber;
    private Double score;
    private Double accuracy;
    private Boolean completed;
    private Boolean autoSubmitted;
}
