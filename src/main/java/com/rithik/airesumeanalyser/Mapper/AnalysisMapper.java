package com.rithik.airesumeanalyser.Mapper;

import com.rithik.airesumeanalyser.Dto.response.AnalysisResponse;
import com.rithik.airesumeanalyser.Entity.Analysis;
import org.springframework.stereotype.Component;

@Component
public class AnalysisMapper {

    public AnalysisResponse toResponse(Analysis analysis) {

        if (analysis == null) {
            return null;
        }

        return AnalysisResponse.builder()
                .id(analysis.getId())
                .resumeId(analysis.getResume().getId())
                .jobDescriptionId(analysis.getJobDescription().getId())
                .overallScore(analysis.getOverallScore())
                .matchedSkills(analysis.getMatchedSkills())
                .missingSkills(analysis.getMissingSkills())
                .strengths(analysis.getStrengths())
                .weaknesses(analysis.getWeaknesses())
                .suggestions(analysis.getSuggestions())
                .aiModel(analysis.getAiModel())
                .promptVersion(analysis.getPromptVersion())
                .analyzedAt(analysis.getAnalyzedAt())
                .build();
    }

}