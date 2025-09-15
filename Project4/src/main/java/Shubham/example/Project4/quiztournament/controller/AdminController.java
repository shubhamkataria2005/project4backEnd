package Shubham.example.Project4.quiztournament.controller;

import Shubham.example.Project4.quiztournament.dto.QuizTournamentRequest;
import Shubham.example.Project4.quiztournament.entity.QuizTournament;
import Shubham.example.Project4.quiztournament.service.QuizService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private QuizService quizService;

    @PostMapping("/tournaments")
    public ResponseEntity<?> createTournament(@Valid @RequestBody QuizTournamentRequest tournamentRequest) {
        QuizTournament tournament = new QuizTournament();
        tournament.setName(tournamentRequest.getName());
        tournament.setCategory(tournamentRequest.getCategory());
        tournament.setDifficulty(tournamentRequest.getDifficulty());
        tournament.setStartDate(tournamentRequest.getStartDate());
        tournament.setEndDate(tournamentRequest.getEndDate());
        tournament.setMinPassingScore(tournamentRequest.getMinPassingScore());

        QuizTournament createdTournament = quizService.createTournament(tournament);
        quizService.fetchQuestionsFromOpenTDB(createdTournament);

        return ResponseEntity.ok("Tournament created successfully");
    }

    @GetMapping("/tournaments")
    public List<QuizTournament> getAllTournaments() {
        return quizService.getOngoingTournaments(); // This should be changed to get all tournaments
    }

    // Add more admin endpoints as needed
}