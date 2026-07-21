package com.rithik.airesumeanalyser.Ai.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rithik.airesumeanalyser.Ai.client.GeminiClient;
import com.rithik.airesumeanalyser.Ai.dto.JobDescriptionExtractionResult;
import com.rithik.airesumeanalyser.Ai.prompt.PromptBuilder;
import com.rithik.airesumeanalyser.Exception.GeminiIntegrationException;
import org.springframework.stereotype.Service;

@Service
public class GeminiJobDescriptionExtractionServiceImpl
        implements GeminiJobDescriptionExtractionService {

    private final GeminiClient geminiClient;
    private final PromptBuilder promptBuilder;
    private final ObjectMapper objectMapper;

    public GeminiJobDescriptionExtractionServiceImpl(
            GeminiClient geminiClient,
            PromptBuilder promptBuilder,
            ObjectMapper objectMapper
    ) {
        this.geminiClient = geminiClient;
        this.promptBuilder = promptBuilder;
        this.objectMapper = objectMapper;
    }

    @Override
    public JobDescriptionExtractionResult extract(String rawText) {

        String prompt =
                promptBuilder.buildJobDescriptionExtractionPrompt(rawText);

        String json =
                geminiClient.generateContent(prompt);

        System.out.println("========== GEMINI JOB DESCRIPTION ==========");
        System.out.println(json);
        System.out.println("============================================");

        try {

            return objectMapper.readValue(
                    json,
                    JobDescriptionExtractionResult.class
            );

        } catch (JsonProcessingException e) {

            throw new GeminiIntegrationException(
                    "Failed to parse Gemini Job Description response.",
                    e
            );

        }
    }
}