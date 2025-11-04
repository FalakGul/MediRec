package com.medirec.medirec.controller;

import com.medirec.medirec.model.HealthSurvey;
import com.medirec.medirec.service.HealthSurveyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/health-survey")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class HealthSurveyController {

    private final HealthSurveyService healthSurveyService;

    @PostMapping("/{userId}")
    public ResponseEntity<?> submitSurvey(@PathVariable Long userId,
                                          @RequestBody HealthSurvey survey) {
        try {
            HealthSurvey savedSurvey = healthSurveyService.submitSurvey(userId, survey);
            return ResponseEntity.ok(savedSurvey);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getSurvey(@PathVariable Long userId) {
        try {
            HealthSurvey survey = healthSurveyService.getSurveyByUserId(userId);
            return ResponseEntity.ok(survey);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{userId}/status")
    public ResponseEntity<Boolean> hasCompletedSurvey(@PathVariable Long userId) {
        try {
            boolean hasSurvey = healthSurveyService.hasUserCompletedSurvey(userId);
            return ResponseEntity.ok(hasSurvey);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.ok(false);
        }
    }
}