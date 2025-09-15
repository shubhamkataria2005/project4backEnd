package Shubham.example.Project4.quiztournament.service;

import Shubham.example.Project4.quiztournament.dto.LoginRequest;
import Shubham.example.Project4.quiztournament.entity.Admin;
import Shubham.example.Project4.quiztournament.entity.Player;
import Shubham.example.Project4.quiztournament.repository.AdminRepository;
import Shubham.example.Project4.quiztournament.repository.PlayerRepository;
import Shubham.example.Project4.quiztournament.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PlayerRepository playerRepository;

    public String authenticateUser(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        return tokenProvider.generateToken(authentication);
    }

    public String getUserRole(String username) {
        Optional<Admin> admin = adminRepository.findByUsername(username);
        if (admin.isPresent()) {
            return "ADMIN";
        }

        Optional<Player> player = playerRepository.findByUsername(username);
        if (player.isPresent()) {
            return "PLAYER";
        }

        throw new RuntimeException("User not found: " + username);
    }
}