package Shubham.example.Project4.quiztournament.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "players")
@EqualsAndHashCode(callSuper = true)
public class Player extends User {
    private Integer totalScore = 0;
    private Integer tournamentsPlayed = 0;
    private LocalDateTime lastActive;

    @OneToMany(mappedBy = "player", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QuizParticipation> participations = new ArrayList<>();

    @OneToMany(mappedBy = "player", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QuizLike> likes = new ArrayList<>();


}