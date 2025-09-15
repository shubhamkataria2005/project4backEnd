package Shubham.example.Project4.quiztournament.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "questions")
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String questionText;

    private String correctAnswer;

    @Column(columnDefinition = "JSON")
    private String incorrectAnswers; // Stored as JSON array

    @ManyToOne
    @JoinColumn(name = "tournament_id")
    private QuizTournament tournament;
}