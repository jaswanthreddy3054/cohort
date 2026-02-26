package com.cognizant.cohort.service;

import com.cognizant.cohort.repository.UserRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    // --- MANUAL CONSTRUCTOR (Fixes "blank final field" error) ---
    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Find our database user
        var userEntity = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        // Convert to Spring Security User
        return User.builder()
                .username(userEntity.getUsername()) // Now these methods exist!
                .password(userEntity.getPassword())
                .roles(userEntity.getRole())
                .build();
    }
}