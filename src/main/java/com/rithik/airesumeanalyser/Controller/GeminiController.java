package com.rithik.airesumeanalyser.Controller;

import com.rithik.airesumeanalyser.Ai.service.GeminiHealthService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GeminiController {

    private final GeminiHealthService healthService;

    public GeminiController(GeminiHealthService healthService) {
        this.healthService = healthService;
    }

    @GetMapping("/api/gemini/health")
    public String health() {
        return healthService.testConnection();
    }
}