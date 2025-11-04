package com.medirec.medirec.repository;

import com.medirec.medirec.model.MedicalReport;
import com.medirec.medirec.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicalReportRepository extends JpaRepository<MedicalReport, Long> {

    // Retrieve most recent 3 reports for a given user
    List<MedicalReport> findTop3ByUserOrderByUploadDateDesc(User user);

    // Retrieve all reports by user
    List<MedicalReport> findAllByUser(User user);
}
