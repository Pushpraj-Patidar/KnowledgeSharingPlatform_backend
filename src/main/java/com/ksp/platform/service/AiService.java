package com.ksp.platform.service;

import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@Service
public class AiService {

    // Mock AI Service since we are just mocking the OpenAI integration according to
    // instructions

    public Map<String, Object> improveContent(String originalContent) {
        Map<String, Object> response = new HashMap<>();
        response.put("improvedContent", "This is an AI-improved version of: "
                + originalContent.substring(0, Math.min(50, originalContent.length())) + "...");
        response.put("suggestedTitle", "AI Suggested Awesome Title");
        response.put("summary",
                "This article briefly discusses the core concepts introduced in the text, providing a highly synthesized overview.");
        response.put("suggestedTags", Arrays.asList("AI", "Optimization", "Tech"));
        return response;
    }

    public String generateSummary(String content) {
        return "Auto-generated AI summary of the content: " + content.substring(0, Math.min(50, content.length()))
                + "...";
    }
}
