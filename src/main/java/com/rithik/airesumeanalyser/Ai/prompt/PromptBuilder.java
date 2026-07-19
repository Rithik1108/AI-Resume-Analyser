package com.rithik.airesumeanalyser.Ai.prompt;

import org.springframework.stereotype.Component;

@Component
public class PromptBuilder {

    public String buildResumeExtractionPrompt(String rawText) {

        return """
                Return ONLY valid JSON.
                
                Every array must contain ONLY strings.
                
                Do not return objects.
                
                Education should be a single descriptive string.
                
                Example:
                
                {
                  "skills": [
                    "Java",
                    "Spring Boot"
                  ],
                  "education": [
                    "B.Tech in Computer Science, ABC University, 2027"
                  ],
                  "experience": [
                    "Backend Intern at XYZ Pvt Ltd"
                  ],
                  "projects": [
                    "AI Resume Analyzer - Java, Spring Boot, MySQL"
                  ],
                  "certifications": [
                    "AWS Cloud Practitioner"
                  ]
                }
                %s
                """.formatted(rawText);
    }
}