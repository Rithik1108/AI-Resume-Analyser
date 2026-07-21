package com.rithik.airesumeanalyser.Ai.service;

import com.rithik.airesumeanalyser.Ai.dto.JobDescriptionExtractionResult;

public interface GeminiJobDescriptionExtractionService {

    JobDescriptionExtractionResult extract(String rawText);

}