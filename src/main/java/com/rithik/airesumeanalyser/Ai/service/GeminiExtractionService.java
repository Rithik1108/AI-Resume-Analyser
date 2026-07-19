package com.rithik.airesumeanalyser.Ai.service;

import com.rithik.airesumeanalyser.Ai.dto.ResumeExtractionResult;

public interface GeminiExtractionService {

    ResumeExtractionResult extract(String rawText);

}