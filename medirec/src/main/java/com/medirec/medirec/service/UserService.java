package com.medirec.medirec.service;

import com.medirec.medirec.model.HealthSurvey;
import com.medirec.medirec.model.User;
import com.medirec.medirec.repository.HealthSurveyRepository;
import com.medirec.medirec.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepo;
    private final HealthSurveyRepository surveyRepo;
    private final PasswordEncoder passwordEncoder;

    /**
     * Registers a new user with encrypted password.
     */
    public User register(User user) {
        // prevent duplicate CNIC registration
        if (userRepo.existsByCnic(user.getCnic())) {
            throw new IllegalArgumentException("User with this CNIC already exists.");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepo.save(user);
    }

    /**
     * Completes a health survey for the given user.
     */
    public HealthSurvey completeSurvey(Long userId, HealthSurvey survey) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with ID: " + userId));
        survey.setUser(user);
        return surveyRepo.save(survey);
    }

    /**
     * Finds a user by CNIC.
     */
    public Optional<User> findByCnic(String cnic) {
        return userRepo.findByCnic(cnic);
    }
    // Add this method to your existing UserService.java
    public boolean hasCompletedSurvey(Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return surveyRepo.findByUser(user).isPresent();
    }
}
