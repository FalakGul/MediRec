package com.medirec.medirec.Controller;

import com.medirec.medirec.dto.PatientDetailDTO;
import com.medirec.medirec.model.User;
import com.medirec.medirec.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * PatientController allows authorized ambulance employees
 * to retrieve patient medical data using CNIC or ID.
 */
@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PatientController {

    private final PatientService patientService;

    /**
     * Finds a patient by CNIC (used by ambulance employees).
     */
    @PreAuthorize("hasRole('EMPLOYEE')")
    @GetMapping("/search")
    public ResponseEntity<User> findByCnic(@RequestParam String cnic) {
        try {
            User patient = patientService.findByCnic(cnic);
            return ResponseEntity.ok(patient);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    /**
     * Gets full patient details including survey and latest reports.
     */
    @PreAuthorize("hasRole('EMPLOYEE')")
    @GetMapping("/{id}")
    public ResponseEntity<PatientDetailDTO> getPatientDetails(@PathVariable Long id) {
        PatientDetailDTO details = patientService.getDetail(id);
        return ResponseEntity.ok(details);
    }
}
