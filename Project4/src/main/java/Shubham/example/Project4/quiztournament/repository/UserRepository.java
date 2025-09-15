package Shubham.example.Project4.quiztournament.repository;

import Shubham.example.Project4.quiztournament.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.Optional;

@NoRepositoryBean
public interface UserRepository<T extends User> extends JpaRepository<T, Long> {
    Optional<T> findByUsername(String username);
    Optional<T> findByEmail(String email);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}