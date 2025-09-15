package Shubham.example.Project4.quiztournament.dto;

import lombok.Data;

import java.util.List;

@Data
public class QuestionDTO {
    private Long id;
    private String questionText;
    private String correctAnswer;
    private List<String> incorrectAnswers;
    private List<String> allAnswers; // For shuffling
}