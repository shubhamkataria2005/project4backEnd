package Shubham.example.Project4.quiztournament.entity;

import Shubham.example.Project4.quiztournament.entity.Question;
import Shubham.example.Project4.quiztournament.entity.QuizLike;
import Shubham.example.Project4.quiztournament.entity.QuizParticipation;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "quiz_tournaments")
public class QuizTournament {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @NotBlank
    private String category;

    @NotBlank
    private String difficulty; // EASY, MEDIUM, HARD

    private LocalDateTime startDate;
    private LocalDateTime endDate;

    @Min(0)
    private Integer minPassingScore = 60; // percentage

    private boolean active = true;

    @OneToMany(mappedBy = "tournament", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Question> questions = new ArrayList<>();

    @OneToMany(mappedBy = "tournament", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QuizParticipation> participations = new ArrayList<>();

    @OneToMany(mappedBy = "tournament", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QuizLike> likes = new ArrayList<>();

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public void setQuestions(List<Question> questions) {
        this.questions = questions;
    }

    public List<QuizParticipation> getParticipations() {
        return participations;
    }

    public void setParticipations(List<QuizParticipation> participations) {
        this.participations = participations;
    }

    public List<QuizLike> getLikes() {
        return likes;
    }

    public void setLikes(List<QuizLike> likes) {
        this.likes = likes;
    }
}