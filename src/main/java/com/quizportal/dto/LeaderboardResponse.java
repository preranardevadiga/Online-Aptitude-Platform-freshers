package com.quizportal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaderboardResponse {
    private Long userId;
    private String username;
    private String fullName;
    private Integer rank;
    private Integer totalPoints;
    private Integer totalTestsCompleted;
    private Double highestScore;
    private Double averageScore;
}
