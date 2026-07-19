package com.rithik.airesumeanalyser.Controller;

import com.rithik.airesumeanalyser.Ai.dto.ResumeExtractionResult;
import com.rithik.airesumeanalyser.Ai.service.GeminiExtractionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/gemini")
public class GeminiExtractionController {

    private final GeminiExtractionService extractionService;

    public GeminiExtractionController(
            GeminiExtractionService extractionService) {
        this.extractionService = extractionService;
    }

    @PostMapping("/extract")
    public ResumeExtractionResult extract(
            @RequestBody String rawText) {

        return extractionService.extract(rawText);
    }
}