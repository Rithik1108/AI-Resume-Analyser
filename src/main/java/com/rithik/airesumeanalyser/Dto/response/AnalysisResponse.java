package com.rithik.airesumeanalyser.Dto.response;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
public class AnalysisResponse {

    private Long id;

    private Long resumeId;

    private Long jobDescriptionId;

    private BigDecimal overallScore;

    private List<String> matchedSkills;

    private List<String> missingSkills;

    private List<String> strengths;

    private List<String> weaknesses;

    private List<String> suggestions;

    private String aiModel;

    private String promptVersion;

    private LocalDateTime analyzedAt;

}