package com.medirec.medirec.repository;

import com.medirec.medirec.model.HealthSurvey;
import com.medirec.medirec.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HealthSurveyRepository extends JpaRepository<HealthSurvey, Long> {

    // If a user can have multiple surveys (safer design)
    List<HealthSurvey> findAllByUser(User user);

    // If only one survey per user (optional alternative)
    Optional<HealthSurvey> findByUser(User user);
}
