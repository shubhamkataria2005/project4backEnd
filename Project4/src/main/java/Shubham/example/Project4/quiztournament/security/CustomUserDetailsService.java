package Shubham.example.Project4.quiztournament.security;

import Shubham.example.Project4.quiztournament.entity.Admin;
import Shubham.example.Project4.quiztournament.entity.Player;
import Shubham.example.Project4.quiztournament.repository.AdminRepository;
import Shubham.example.Project4.quiztournament.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PlayerRepository playerRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Check if user is an admin
        Optional<Admin> admin = adminRepository.findByUsername(username);
        if (admin.isPresent()) {
            return buildUserDetails(admin.get().getUsername(), admin.get().getPassword(), "ROLE_ADMIN");
        }

        // Check if user is a player
        Optional<Player> player = playerRepository.findByUsername(username);
        if (player.isPresent()) {
            return buildUserDetails(player.get().getUsername(), player.get().getPassword(), "ROLE_PLAYER");
        }

        throw new UsernameNotFoundException("User not found with username: " + username);
    }

    private UserDetails buildUserDetails(String username, String password, String role) {
        Collection<? extends GrantedAuthority> authorities = Collections.singletonList(
                new SimpleGrantedAuthority(role)
        );

        return new org.springframework.security.core.userdetails.User(
                username,
                password,
                authorities
        );
    }
}