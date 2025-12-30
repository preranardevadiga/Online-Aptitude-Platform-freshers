package com.quizportal.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.Map;

@Data
public class SubmitTestRequest {
    @NotNull(message = "Test ID is required")
    private Long testId;
    
    @NotNull(message = "Answers are required")
    private Map<Long, String> answers; // questionId -> selectedOption (A/B/C/D)
    
    private Integer timeTakenSeconds; // Time taken to complete the test
    private Boolean autoSubmitted = false; // Whether test was auto-submitted due to timeout
}
