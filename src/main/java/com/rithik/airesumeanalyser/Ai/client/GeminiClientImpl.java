package com.rithik.airesumeanalyser.Ai.client;

import com.rithik.airesumeanalyser.Ai.config.GeminiProperties;
import com.rithik.airesumeanalyser.Ai.dto.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class GeminiClientImpl implements GeminiClient {

    private final RestClient restClient;
    private final GeminiProperties properties;

    public GeminiClientImpl(RestClient restClient,
                            GeminiProperties properties) {
        this.restClient = restClient;
        this.properties = properties;
    }

    @Override
    public String generateContent(String prompt) {

        GeminiRequest request = new GeminiRequest(
                List.of(
                        new Content(
                                List.of(
                                        new Part(prompt)
                                )
                        )
                )
        );

        GeminiResponse response = restClient.post()
                .uri(
                        properties.getBaseUrl()
                                + "/v1beta/models/"
                                + properties.getModel()
                                + ":generateContent?key="
                                + properties.getApiKey()
                )
                .body(request)
                .retrieve()
                .body(GeminiResponse.class);

        if (response == null
                || response.getCandidates() == null
                || response.getCandidates().isEmpty()) {

            throw new RuntimeException("Empty response received from Gemini.");
        }

        return response.getCandidates()
                .getFirst()
                .getContent()
                .getParts()
                .getFirst()
                .getText();
    }
}