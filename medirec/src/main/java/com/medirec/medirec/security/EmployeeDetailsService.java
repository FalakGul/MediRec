package com.medirec.medirec.security;

import com.medirec.medirec.model.AmbulanceEmployee;
import com.medirec.medirec.repository.AmbulanceEmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
@Primary
@RequiredArgsConstructor
public class EmployeeDetailsService implements UserDetailsService {

    private final AmbulanceEmployeeRepository employeeRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AmbulanceEmployee employee = employeeRepo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Employee not found: " + username));

        return User.builder()
                .username(employee.getUsername())
                .password(employee.getPassword())
                .roles("EMPLOYEE")
                .build();
    }
}
