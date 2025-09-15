package Shubham.example.Project4.quiztournament.repository;

import Shubham.example.Project4.quiztournament.entity.QuizTournament;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface QuizTournamentRepository extends JpaRepository<QuizTournament, Long> {
    List<QuizTournament> findByStartDateAfterOrderByStartDateAsc(LocalDateTime date);
    List<QuizTournament> findByEndDateBeforeOrderByEndDateDesc(LocalDateTime date);

    @Query("SELECT qt FROM QuizTournament qt WHERE qt.startDate <= :now AND qt.endDate >= :now")
    List<QuizTournament> findOngoingTournaments(LocalDateTime now);

    @Query("SELECT qt FROM QuizTournament qt WHERE qt.id IN " +
            "(SELECT qp.tournament.id FROM QuizParticipation qp WHERE qp.player.id = :playerId)")
    List<QuizTournament> findParticipatedTournamentsByPlayerId(Long playerId);
}