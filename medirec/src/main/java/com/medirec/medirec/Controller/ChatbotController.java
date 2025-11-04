package com.medirec.medirec.Controller;

import com.medirec.medirec.service.ChatbotService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * ChatbotController provides a simple health chatbot endpoint
 * where users can ask basic health-related questions.
 */
@RestController
@RequestMapping("/api/chatbot")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ChatbotController {

    private final ChatbotService chatbotService;

    /**
     * Accepts a user query and returns a chatbot response.
     */
    @PostMapping("/query")
    public ResponseEntity<String> ask(@RequestBody String query) {
        String response = chatbotService.answer(query);
        return ResponseEntity.ok(response);
    }
}
