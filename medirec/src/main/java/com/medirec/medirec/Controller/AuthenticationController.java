package com.medirec.medirec.Controller;

import com.medirec.medirec.model.User;
import com.medirec.medirec.security.JwtUtil;
import com.medirec.medirec.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthenticationController {

    private final AuthenticationManager authManager;
    private final UserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final UserService userService;

    @PostMapping("/login-patient")
    public ResponseEntity<?> loginPatient(@RequestParam String cnic,
                                          @RequestParam String password) {
        try {
            // Find user by CNIC
            User user = userService.findByCnic(cnic)
                    .orElseThrow(() -> new BadCredentialsException("User not found"));

            // Verify password
            if (!passwordEncoder.matches(password, user.getPassword())) {
                throw new BadCredentialsException("Invalid password");
            }

            // Generate token for patient
            String token = jwtUtil.generate("PATIENT_" + user.getCnic());

            return ResponseEntity.ok("Bearer " + token);

        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(401).body("Invalid CNIC or password");
        }
    }

    /**
     * Authenticates ambulance employee and returns JWT token.
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String username,
                                   @RequestParam String password) {
        try {
            authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );

            UserDetails userDetails = userDetailsService.loadUserByUsername(username);
            String token = jwtUtil.generate(userDetails.getUsername());

            return ResponseEntity.ok("Bearer " + token);

        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }
}