package Shubham.example.Project4.quiztournament.repository;

import Shubham.example.Project4.quiztournament.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByTournamentId(Long tournamentId);
}