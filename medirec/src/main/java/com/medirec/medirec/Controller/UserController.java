package com.medirec.medirec.Controller;

import com.medirec.medirec.model.HealthSurvey;
import com.medirec.medirec.model.User;
import com.medirec.medirec.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * UserController handles registration and health survey submission
 * for MediRec users. It exposes RESTful endpoints for the frontend.
 */
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Allow frontend access (adjust later if needed)
public class UserController {

    private final UserService userService;

    /**
     * Registers a new user.
     * @param user user details sent from registration form
     * @return created User with 201 status
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        try {
            User saved = userService.register(user);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
        }
    }

    /**
     * Submits or updates a health survey for the given user.
     * @param userId  user identifier
     * @param survey  health survey data
     */
    @PostMapping("/{userId}/survey")
    public ResponseEntity<HealthSurvey> submitSurvey(@PathVariable Long userId,
                                                     @RequestBody HealthSurvey survey) {
        return ResponseEntity.ok(userService.completeSurvey(userId, survey));
    }
}
