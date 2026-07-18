package com.rithik.airesumeanalyser.Ai.service;

import com.rithik.airesumeanalyser.Ai.client.GeminiClient;
import org.springframework.stereotype.Service;

@Service
public class GeminiHealthServiceImpl implements GeminiHealthService {

    private final GeminiClient geminiClient;

    public GeminiHealthServiceImpl(GeminiClient geminiClient) {
        this.geminiClient = geminiClient;
    }

    @Override
    public String testConnection() {
        return geminiClient.generateContent("Reply with exactly: Hello");
    }
}