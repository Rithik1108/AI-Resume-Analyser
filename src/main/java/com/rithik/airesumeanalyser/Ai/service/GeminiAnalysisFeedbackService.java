package com.rithik.airesumeanalyser.Ai.service;

import com.rithik.airesumeanalyser.Ai.dto.AnalysisFeedbackResult;

public interface GeminiAnalysisFeedbackService {

    AnalysisFeedbackResult generateFeedback(String resumeText,
                                            String jobDescriptionText);
}