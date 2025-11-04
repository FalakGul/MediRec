package com.medirec.medirec.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "medical_reports")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicalReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 255)
    private String filePath;

    @Column(nullable = false)
    private LocalDateTime uploadDate;

    @Column(length = 255)
    private String analysisResult;

    @PrePersist
    public void onCreate() {
        // Automatically set upload time if not provided
        if (uploadDate == null) {
            uploadDate = LocalDateTime.now();
        }
    }
}
