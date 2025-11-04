package com.medirec.medirec.service;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

/**
 * ChatbotService provides basic rule-based responses to common health queries.
 * This service can later be extended with AI/NLP for intelligent conversations.
 */
@Service
public class ChatbotService {

    private final Map<String, String> knowledgeBase = new HashMap<>();

    public ChatbotService() {
        // Initialize a simple rule-based knowledge base
        knowledgeBase.put("diabetes", "For diabetes: Monitor blood sugar, avoid sugary foods, and follow your doctor's advice.");
        knowledgeBase.put("allergy", "For allergies: Avoid known allergens and always carry prescribed antihistamines or epinephrine.");
        knowledgeBase.put("heart", "For heart health: Exercise regularly, avoid smoking, and maintain a balanced diet.");
        knowledgeBase.put("asthma", "For asthma: Carry your inhaler, avoid smoke and dust, and follow your treatment plan.");
        knowledgeBase.put("blood pressure", "For high blood pressure: Reduce salt intake, exercise, and take medications as prescribed.");
    }

    /**
     * Returns a simple rule-based answer to user queries.
     *
     * @param query user's question or statement
     * @return chatbot response string
     */
    public String answer(String query) {
        if (query == null || query.trim().isEmpty()) {
            return "Please type a health-related question.";
        }

        String q = query.toLowerCase();

        // Match query against known keywords
        for (Map.Entry<String, String> entry : knowledgeBase.entrySet()) {
            if (q.contains(entry.getKey())) {
                return entry.getValue();
            }
        }
        return q;
    }
}