package com.quizportal.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TestRequest {
    @NotBlank(message = "Title is required")
    private String title;
    
    private String description;
    
    @NotNull(message = "Time per question is required")
    @Min(value = 5, message = "Time per question must be at least 5 seconds")
    private Integer timePerQuestion;
}
