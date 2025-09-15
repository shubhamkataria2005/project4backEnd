package Shubham.example.Project4.quiztournament.controller;

import Shubham.example.Project4.quiztournament.entity.QuizTournament;
import Shubham.example.Project4.quiztournament.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/player")
public class PlayerController {

    @Autowired
    private QuizService quizService;

    @GetMapping("/tournaments/ongoing")
    public List<QuizTournament> getOngoingTournaments() {
        return quizService.getOngoingTournaments();
    }

    @GetMapping("/tournaments/upcoming")
    public List<QuizTournament> getUpcomingTournaments() {
        return quizService.getUpcomingTournaments();
    }

    @GetMapping("/tournaments/past")
    public List<QuizTournament> getPastTournaments() {
        return quizService.getPastTournaments();
    }

    // Add more player endpoints as needed
}