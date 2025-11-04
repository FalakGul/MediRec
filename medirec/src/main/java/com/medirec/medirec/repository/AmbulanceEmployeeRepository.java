package com.medirec.medirec.repository;

import com.medirec.medirec.model.AmbulanceEmployee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AmbulanceEmployeeRepository extends JpaRepository<AmbulanceEmployee, Long> {

    // Find an employee by username (for login/authentication)
    Optional<AmbulanceEmployee> findByUsername(String username);

    // Check if username exists during registration or config
    boolean existsByUsername(String username);
}
