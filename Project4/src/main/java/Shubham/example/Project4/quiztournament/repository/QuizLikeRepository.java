package Shubham.example.Project4.quiztournament.repository;

import Shubham.example.Project4.quiztournament.entity.QuizLike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface QuizLikeRepository extends JpaRepository<QuizLike, Long> {
    Optional<QuizLike> findByPlayerIdAndTournamentId(Long playerId, Long tournamentId);
    Long countByTournamentId(Long tournamentId);
    boolean existsByPlayerIdAndTournamentId(Long playerId, Long tournamentId);
}