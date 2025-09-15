package Shubham.example.Project4.quiztournament.repository;

import Shubham.example.Project4.quiztournament.entity.QuizParticipation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuizParticipationRepository extends JpaRepository<QuizParticipation, Long> {
    Optional<QuizParticipation> findByPlayerIdAndTournamentId(Long playerId, Long tournamentId);
    List<QuizParticipation> findByTournamentIdOrderByScoreDesc(Long tournamentId);

    @Query("SELECT COUNT(qp) FROM QuizParticipation qp WHERE qp.tournament.id = :tournamentId")
    Long countByTournamentId(Long tournamentId);

    @Query("SELECT AVG(qp.score) FROM QuizParticipation qp WHERE qp.tournament.id = :tournamentId")
    Double findAverageScoreByTournamentId(Long tournamentId);
}