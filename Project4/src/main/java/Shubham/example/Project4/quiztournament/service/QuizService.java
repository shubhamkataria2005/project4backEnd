package Shubham.example.Project4.quiztournament.service;

import Shubham.example.Project4.quiztournament.entity.Question;
import Shubham.example.Project4.quiztournament.entity.QuizTournament;
import Shubham.example.Project4.quiztournament.repository.QuestionRepository;
import Shubham.example.Project4.quiztournament.repository.QuizTournamentRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class QuizService {

    @Autowired
    private QuizTournamentRepository quizTournamentRepository;

    @Autowired
    private QuestionRepository questionRepository;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public QuizTournament createTournament(QuizTournament tournament) {
        return quizTournamentRepository.save(tournament);
    }

    public void fetchQuestionsFromOpenTDB(QuizTournament tournament) {
        try {
            String url = String.format("https://opentdb.com/api.php?amount=10&category=%s&difficulty=%s&type=multiple",
                    getCategoryCode(tournament.getCategory()), tournament.getDifficulty().toLowerCase());

            String response = restTemplate.getForObject(url, String.class);
            JsonNode root = objectMapper.readTree(response);
            JsonNode results = root.path("results");

            for (JsonNode result : results) {
                Question question = new Question();
                question.setQuestionText(result.path("question").asText());
                question.setCorrectAnswer(result.path("correct_answer").asText());

                // Store incorrect answers as JSON array
                JsonNode incorrectAnswers = result.path("incorrect_answers");
                question.setIncorrectAnswers(incorrectAnswers.toString());

                question.setTournament(tournament);
                questionRepository.save(question);
            }
        } catch (Exception e) {
            System.err.println("Error fetching questions from OpenTDB: " + e.getMessage());
        }
    }

    private String getCategoryCode(String category) {
        switch (category.toLowerCase()) {
            case "general knowledge": return "9";
            case "entertainment: books": return "10";
            case "entertainment: film": return "11";
            case "entertainment: music": return "12";
            case "entertainment: musicals & theatres": return "13";
            case "entertainment: television": return "14";
            case "entertainment: video games": return "15";
            case "entertainment: board games": return "16";
            case "science & nature": return "17";
            case "science: computers": return "18";
            case "science: mathematics": return "19";
            case "mythology": return "20";
            case "sports": return "21";
            case "geography": return "22";
            case "history": return "23";
            case "politics": return "24";
            case "art": return "25";
            case "celebrities": return "26";
            case "animals": return "27";
            case "vehicles": return "28";
            case "entertainment: comics": return "29";
            case "science: gadgets": return "30";
            case "entertainment: japanese anime & manga": return "31";
            case "entertainment: cartoon & animations": return "32";
            default: return "9"; // General Knowledge as default
        }
    }

    public List<QuizTournament> getOngoingTournaments() {
        return quizTournamentRepository.findOngoingTournaments(LocalDateTime.now());
    }

    public List<QuizTournament> getUpcomingTournaments() {
        return quizTournamentRepository.findByStartDateAfterOrderByStartDateAsc(LocalDateTime.now());
    }

    public List<QuizTournament> getPastTournaments() {
        return quizTournamentRepository.findByEndDateBeforeOrderByEndDateDesc(LocalDateTime.now());
    }
}