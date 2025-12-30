package com.quizportal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TestResponse {
    private Long id;
    private String title;
    private String description;
    private Integer timePerQuestion;
    private Integer totalQuestions;
    private LocalDateTime createdAt;
    private String createdBy;
    private Boolean active;
    private Integer totalTimeMinutes;
    private String categoryName;
}
