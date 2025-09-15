package Shubham.example.Project4.quiztournament.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ScoreResponse {
    private String playerName;
    private Integer score;
    private LocalDateTime completedDate;
    private Long totalPlayers;
    private Double averageScore;
    private Long likesCount;
}