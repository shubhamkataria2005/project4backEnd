package Shubham.example.Project4.quiztournament.service;

import Shubham.example.Project4.quiztournament.entity.Question;
import Shubham.example.Project4.quiztournament.entity.QuizTournament;
import Shubham.example.Project4.quiztournament.repository.QuestionRepository;
import Shubham.example.Project4.quiztournament.repository.QuizTournamentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
public class QuizService {

    @Autowired
    private QuizTournamentRepository quizTournamentRepository;

    @Autowired
    private QuestionRepository questionRepository;

    private final RestTemplate restTemplate = new RestTemplate();

    public QuizTournament createTournament(QuizTournament tournament) {
        return quizTournamentRepository.save(tournament);
    }

    public void fetchQuestionsFromOpenTDB(QuizTournament tournament) {
        String url = String.format("https://opentdb.com/api.php?amount=10&category=%s&difficulty=%s&type=multiple",
                tournament.getCategory(), tournament.getDifficulty().toLowerCase());

        Map response = restTemplate.getForObject(url, Map.class);

        if (response != null && response.containsKey("results")) {
            List<Map<String, Object>> results = (List<Map<String, Object>>) response.get("results");

            for (Map<String, Object> result : results) {
                Question question = new Question();
                question.setQuestionText((String) result.get("question"));
                question.setCorrectAnswer((String) result.get("correct_answer"));

                // Store incorrect answers as JSON array
                List<String> incorrectAnswers = (List<String>) result.get("incorrect_answers");
                question.setIncorrectAnswers("[\"" + String.join("\",\"", incorrectAnswers) + "\"]");

                question.setTournament(tournament);
                questionRepository.save(question);
            }
        }
    }

    public List<QuizTournament> getOngoingTournaments() {
        return quizTournamentRepository.findOngoingTournaments(java.time.LocalDateTime.now());
    }

    public List<QuizTournament> getUpcomingTournaments() {
        return quizTournamentRepository.findByStartDateAfterOrderByStartDateAsc(java.time.LocalDateTime.now());
    }

    public List<QuizTournament> getPastTournaments() {
        return quizTournamentRepository.findByEndDateBeforeOrderByEndDateDesc(java.time.LocalDateTime.now());
    }
}