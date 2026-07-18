package com.rithik.airesumeanalyser.Ats;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
@AllArgsConstructor
public class AtsAnalysisResult {

    private int overallScore;

    private List<String> matchedSkills;

    private List<String> missingSkills;

    private List<String> extraSkills;

    private List<String> recommendations;

}