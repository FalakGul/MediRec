package com.medirec.medirec.Controller;

import com.medirec.medirec.model.MedicalReport;
import com.medirec.medirec.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

/**
 * ReportController handles uploading and retrieving
 * medical reports for registered users.
 */
@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ReportController {

    private final ReportService reportService;

    /**
     * Uploads a new medical report for a specific user.
     */
    @PostMapping("/upload")
    public ResponseEntity<?> upload(@RequestParam Long userId,
                                    @RequestParam("file") MultipartFile file) {
        try {
            MedicalReport report = reportService.upload(userId, file);
            return ResponseEntity.status(HttpStatus.CREATED).body(report);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("File upload failed: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    /**
     * Retrieves all reports for a given user.
     */
    @GetMapping("/{userId}")
    public ResponseEntity<List<MedicalReport>> getUserReports(@PathVariable Long userId) {
        List<MedicalReport> reports = reportService.getReportsByUser(userId);
        return ResponseEntity.ok(reports);
    }
}
