package Shubham.example.Project4.quiztournament.service;

import Shubham.example.Project4.quiztournament.entity.Admin;
import Shubham.example.Project4.quiztournament.entity.Player;
import Shubham.example.Project4.quiztournament.entity.User;
import Shubham.example.Project4.quiztournament.repository.AdminRepository;
import Shubham.example.Project4.quiztournament.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PlayerRepository playerRepository;

    public <T extends User> T createUser(T user) {
        // Encode password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Save and return the user
        if (user instanceof Admin) {
            return (T) adminRepository.save((Admin) user);
        } else if (user instanceof Player) {
            return (T) playerRepository.save((Player) user);
        } else {
            throw new IllegalArgumentException("Unsupported user type");
        }
    }

    public boolean usernameExists(String username) {
        return adminRepository.existsByUsername(username) || playerRepository.existsByUsername(username);
    }

    public boolean emailExists(String email) {
        return adminRepository.existsByEmail(email) || playerRepository.existsByEmail(email);
    }
}