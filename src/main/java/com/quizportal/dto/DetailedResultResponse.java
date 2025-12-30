package com.quizportal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetailedResultResponse {
    private Long id;
    private String testName;
    private Integer totalQuestions;
    private Integer correctAnswers;
    private Double percentage;
    private LocalDateTime submittedAt;
    private Integer timeTakenSeconds;
    private List<QuestionResultDetail> questionResults;
}
