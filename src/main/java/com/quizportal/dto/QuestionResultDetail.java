package com.quizportal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionResultDetail {
    private Long questionId;
    private String questionText;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    private String userAnswer; // A, B, C, or D (or null if not answered)
    private String correctAnswer; // A, B, C, or D
    private Boolean isCorrect;
    private String explanation;
    private List<String> steps;
}
