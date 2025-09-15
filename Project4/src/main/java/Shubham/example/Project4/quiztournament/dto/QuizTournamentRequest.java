package Shubham.example.Project4.quiztournament.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public class QuizTournamentRequest {
    @NotBlank
    private String name;

    @NotBlank
    private String category;

    @NotBlank
    private String difficulty;

    private LocalDateTime startDate;
    private LocalDateTime endDate;

    @Min(0)
    private Integer minPassingScore = 60;

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }

    public Integer getMinPassingScore() {
        return minPassingScore;
    }

    public void setMinPassingScore(Integer minPassingScore) {
        this.minPassingScore = minPassingScore;
    }
}