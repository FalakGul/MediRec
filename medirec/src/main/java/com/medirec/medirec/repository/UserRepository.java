package com.medirec.medirec.repository;

import com.medirec.medirec.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by CNIC (used for login or lookup)
    Optional<User> findByCnic(String cnic);

    // Check if CNIC already exists during registration
    boolean existsByCnic(String cnic);
}
