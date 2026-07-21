package com.rithik.airesumeanalyser.Ai.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnalysisFeedbackResult {

    private List<String> strengths;

    private List<String> weaknesses;

    private List<String> suggestions;
}