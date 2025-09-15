package Shubham.example.Project4.quiztournament.dto;

import lombok.Data;

@Data
public class AnswerRequest {
    private Long questionId;
    private String answer;
}