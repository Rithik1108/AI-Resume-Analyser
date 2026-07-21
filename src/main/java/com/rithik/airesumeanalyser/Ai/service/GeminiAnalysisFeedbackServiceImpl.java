package com.rithik.airesumeanalyser.Ai.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rithik.airesumeanalyser.Ai.client.GeminiClient;
import com.rithik.airesumeanalyser.Ai.dto.AnalysisFeedbackResult;
import com.rithik.airesumeanalyser.Ai.prompt.PromptBuilder;
import com.rithik.airesumeanalyser.Ai.service.GeminiAnalysisFeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GeminiAnalysisFeedbackServiceImpl implements GeminiAnalysisFeedbackService {

    private final GeminiClient geminiClient;
    private final PromptBuilder promptBuilder;
    private final ObjectMapper objectMapper;

    @Override
    public AnalysisFeedbackResult generateFeedback(String resumeText,
                                                   String jobDescriptionText) {

        try {

            String prompt = promptBuilder.buildAnalysisFeedbackPrompt(
                    resumeText,
                    jobDescriptionText
            );

            String response = geminiClient.generateContent(prompt);

            return objectMapper.readValue(
                    response,
                    AnalysisFeedbackResult.class
            );

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to generate AI resume feedback.",
                    e
            );
        }
    }
}