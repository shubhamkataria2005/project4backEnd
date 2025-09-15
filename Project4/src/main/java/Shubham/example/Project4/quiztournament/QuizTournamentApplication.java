package Shubham.example.Project4.quiztournament;

import Shubham.example.Project4.quiztournament.entity.Admin;
import Shubham.example.Project4.quiztournament.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class QuizTournamentApplication implements CommandLineRunner {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public static void main(String[] args) {
        SpringApplication.run(QuizTournamentApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Create default admin user if not exists
        if (adminRepository.findByUsername("admin").isEmpty()) {
            Admin admin = new Admin();
            admin.setUsername("admin");
            admin.setPassword("op@1234"); // Will be encoded when saved
            admin.setFirstName("System");
            admin.setLastName("Administrator");
            admin.setEmail("admin@quiztournament.com");
            admin.setFavoriteCategory("General Knowledge");
            admin.setExperienceLevel(10);
            admin.setTimezone("UTC");

            // Encode password before saving
            admin.setPassword(passwordEncoder.encode(admin.getPassword()));
            adminRepository.save(admin);
            System.out.println("Default admin user created: admin/op@1234");
        }
    }
}