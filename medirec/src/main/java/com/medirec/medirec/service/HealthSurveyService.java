package com.medirec.medirec.service;

import com.medirec.medirec.model.HealthSurvey;
import com.medirec.medirec.model.User;
import com.medirec.medirec.repository.HealthSurveyRepository;
import com.medirec.medirec.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class HealthSurveyService {

    private final HealthSurveyRepository surveyRepo;
    private final UserRepository userRepo;

    public HealthSurvey submitSurvey(Long userId, HealthSurvey survey) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        // Check if user already has a survey
        Optional<HealthSurvey> existingSurvey = surveyRepo.findByUser(user);

        if (existingSurvey.isPresent()) {
            // Update existing survey
            HealthSurvey currentSurvey = existingSurvey.get();
            currentSurvey.setBloodGroup(survey.getBloodGroup());
            currentSurvey.setAllergies(survey.getAllergies());
            currentSurvey.setHasDiabetes(survey.isHasDiabetes());
            currentSurvey.setHasHeartCondition(survey.isHasHeartCondition());
            currentSurvey.setHasAsthma(survey.isHasAsthma());
            currentSurvey.setHasHypertension(survey.isHasHypertension());
            currentSurvey.setOtherConditions(survey.getOtherConditions());
            return surveyRepo.save(currentSurvey);
        } else {
            // Create new survey
            survey.setUser(user);
            return surveyRepo.save(survey);
        }
    }

    public HealthSurvey getSurveyByUserId(Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return surveyRepo.findByUser(user)
                .orElseThrow(() -> new IllegalArgumentException("Survey not found for user"));
    }

    public boolean hasUserCompletedSurvey(Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return surveyRepo.findByUser(user).isPresent();
    }
}