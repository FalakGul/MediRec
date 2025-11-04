package com.medirec.medirec.dto;

import com.medirec.medirec.model.*;
import lombok.*;

import java.util.List;

/**
 * PatientDetailDTO is a Data Transfer Object that combines
 * core patient data, health survey info, and recent reports
 * for efficient transfer between service and controller layers.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientDetailDTO {
    private User user;
    private HealthSurvey survey;
    private List<MedicalReport> recentReports;
}
