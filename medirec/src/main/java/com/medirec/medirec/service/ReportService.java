package com.medirec.medirec.service;

import com.medirec.medirec.model.MedicalReport;
import com.medirec.medirec.model.User;
import com.medirec.medirec.repository.MedicalReportRepository;
import com.medirec.medirec.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final UserRepository userRepo;
    private final MedicalReportRepository reportRepo;

    private static final String UPLOAD_DIR = "src/main/resources/static/uploads/";

    /**
     * Uploads a medical report for the given user.
     */
    public MedicalReport upload(Long userId, MultipartFile file) throws IOException {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with ID: " + userId));

        // Ensure upload directory exists
        Path dir = Paths.get(UPLOAD_DIR);
        if (!Files.exists(dir)) Files.createDirectories(dir);

        // Create a unique file name
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path targetPath = dir.resolve(fileName);

        // Save the file physically
        Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);

        // Create DB record
        MedicalReport report = MedicalReport.builder()
                .user(user)
                .filePath("/uploads/" + fileName)
                .uploadDate(LocalDateTime.now())
                .analysisResult(simpleAnalysis()) // placeholder
                .build();

        return reportRepo.save(report);
    }

    /**
     * Retrieves all reports for a user.
     */
    public List<MedicalReport> getReportsByUser(Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with ID: " + userId));
        return reportRepo.findAllByUser(user);
    }

    /**
     * Performs a placeholder "AI" analysis (stub).
     */
    private String simpleAnalysis() {
        return "No critical condition detected (automated analysis).";
    }
}
