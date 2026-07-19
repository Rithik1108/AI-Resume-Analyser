package com.rithik.airesumeanalyser.Ai.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rithik.airesumeanalyser.Ai.client.GeminiClient;
import com.rithik.airesumeanalyser.Ai.dto.ResumeExtractionResult;
import com.rithik.airesumeanalyser.Ai.prompt.PromptBuilder;
import com.rithik.airesumeanalyser.Exception.GeminiIntegrationException;
import org.springframework.stereotype.Service;

@Service
public class GeminiExtractionServiceImpl implements GeminiExtractionService {

    private final GeminiClient geminiClient;
    private final PromptBuilder promptBuilder;
    private final ObjectMapper objectMapper;

    public GeminiExtractionServiceImpl(GeminiClient geminiClient,
                                       PromptBuilder promptBuilder,
                                       ObjectMapper objectMapper) {
        this.geminiClient = geminiClient;
        this.promptBuilder = promptBuilder;
        this.objectMapper = objectMapper;
    }

    @Override
    public ResumeExtractionResult extract(String rawText) {

        String prompt =
                promptBuilder.buildResumeExtractionPrompt(rawText);

        System.out.println("########## BEFORE GEMINI ##########");

        String json = geminiClient.generateContent(prompt);

        System.out.println("########## AFTER GEMINI ##########");
        System.out.println(json);
        System.out.println("##################################");

        try {
            return objectMapper.readValue(
                    json,
                    ResumeExtractionResult.class
            );
        } catch (JsonProcessingException e) {
            throw new GeminiIntegrationException(
                    "Failed to parse Gemini response. Response was:\n" + json,
                    e
            );
        }
    }
}