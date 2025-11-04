package com.medirec.medirec.service;

import com.medirec.medirec.dto.PatientDetailDTO;
import com.medirec.medirec.model.*;
import com.medirec.medirec.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * PatientService handles retrieval of complete patient data
 * including user details, health survey, and recent reports.
 */
@Service
@RequiredArgsConstructor
public class PatientService {

    private final UserRepository userRepo;
    private final HealthSurveyRepository surveyRepo;
    private final MedicalReportRepository reportRepo;

    /**
     * Find a patient by CNIC.
     * Used for ambulance/emergency staff lookups.
     */
    public User findByCnic(String cnic) {
        return userRepo.findByCnic(cnic)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found with CNIC: " + cnic));
    }

    /**
     * Get full patient profile details by user ID.
     */
    public PatientDetailDTO getDetail(Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with ID: " + userId));

        HealthSurvey survey = surveyRepo.findByUser(user).orElse(null);
        List<MedicalReport> recentReports = reportRepo.findTop3ByUserOrderByUploadDateDesc(user);

        return PatientDetailDTO.builder()
                .user(user)
                .survey(survey)
                .recentReports(recentReports)
                .build();
    }
}
