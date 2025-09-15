package Shubham.example.Project4.quiztournament.controller;

import Shubham.example.Project4.quiztournament.dto.AuthResponse;
import Shubham.example.Project4.quiztournament.dto.LoginRequest;
import Shubham.example.Project4.quiztournament.dto.UserRequest;
import Shubham.example.Project4.quiztournament.entity.Admin;
import Shubham.example.Project4.quiztournament.entity.Player;
import Shubham.example.Project4.quiztournament.repository.AdminRepository;
import Shubham.example.Project4.quiztournament.repository.PlayerRepository;
import Shubham.example.Project4.quiztournament.security.JwtTokenProvider;
import Shubham.example.Project4.quiztournament.service.AuthService;
import Shubham.example.Project4.quiztournament.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserService userService;

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            String token = authService.authenticateUser(loginRequest);
            String role = authService.getUserRole(loginRequest.getUsername());

            // Get user details
            if ("ADMIN".equals(role)) {
                Admin admin = adminRepository.findByUsername(loginRequest.getUsername())
                        .orElseThrow(() -> new RuntimeException("Admin not found"));
                return ResponseEntity.ok(new AuthResponse(token, admin.getId(), admin.getUsername(), admin.getEmail(), role));
            } else {
                Player player = playerRepository.findByUsername(loginRequest.getUsername())
                        .orElseThrow(() -> new RuntimeException("Player not found"));
                return ResponseEntity.ok(new AuthResponse(token, player.getId(), player.getUsername(), player.getEmail(), role));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Invalid username or password");
        }
    }

    @PostMapping("/register/admin")
    public ResponseEntity<?> registerAdmin(@Valid @RequestBody UserRequest userRequest) {
        if (userService.usernameExists(userRequest.getUsername())) {
            return ResponseEntity.badRequest().body("Username already exists");
        }
        if (userService.emailExists(userRequest.getEmail())) {
            return ResponseEntity.badRequest().body("Email already exists");
        }

        Admin admin = new Admin();
        mapUserRequestToUser(userRequest, admin);

        Admin createdAdmin = userService.createUser(admin);
        return ResponseEntity.ok("Admin registered successfully");
    }

    @PostMapping("/register/player")
    public ResponseEntity<?> registerPlayer(@Valid @RequestBody UserRequest userRequest) {
        if (userService.usernameExists(userRequest.getUsername())) {
            return ResponseEntity.badRequest().body("Username already exists");
        }
        if (userService.emailExists(userRequest.getEmail())) {
            return ResponseEntity.badRequest().body("Email already exists");
        }

        Player player = new Player();
        mapUserRequestToUser(userRequest, player);

        Player createdPlayer = userService.createUser(player);
        return ResponseEntity.ok("Player registered successfully");
    }

    private void mapUserRequestToUser(UserRequest userRequest, Shubham.example.Project4.quiztournament.entity.User user) {
        user.setUsername(userRequest.getUsername());
        user.setPassword(userRequest.getPassword()); // Will be encoded in service
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setEmail(userRequest.getEmail());
        user.setProfilePicture(userRequest.getProfilePicture());
        user.setFavoriteCategory(userRequest.getFavoriteCategory());
        user.setExperienceLevel(userRequest.getExperienceLevel());
        user.setTimezone(userRequest.getTimezone());
    }
}