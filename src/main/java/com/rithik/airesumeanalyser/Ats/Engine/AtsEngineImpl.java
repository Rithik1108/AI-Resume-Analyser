package com.rithik.airesumeanalyser.Ats.Engine;


import com.rithik.airesumeanalyser.Ats.Checker.ResumeCompletenessChecker;
import com.rithik.airesumeanalyser.Ats.Checker.ResumeCompletenessResult;
import com.rithik.airesumeanalyser.Ats.Matcher.SkillMatcher;
import com.rithik.airesumeanalyser.Ats.Matcher.SkillMatchResult;
import com.rithik.airesumeanalyser.Ats.AtsAnalysisResult;
import com.rithik.airesumeanalyser.Ats.Recommendation.RecommendationGenerator;
import com.rithik.airesumeanalyser.Ats.Scorer.ScoreCalculator;
import com.rithik.airesumeanalyser.Entity.ResumeContent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class AtsEngineImpl implements AtsEngine {

    private final SkillMatcher skillMatcher;
    private final ScoreCalculator scoreCalculator;
    private final ResumeCompletenessChecker resumeCompletenessChecker;
    private final RecommendationGenerator recommendationGenerator;

    @Override
    public AtsAnalysisResult analyze(
            ResumeContent resumeContent,
            List<String> jobDescriptionSkills) {

        SkillMatchResult skillMatchResult =
                skillMatcher.matchSkills(
                        resumeContent.getSkills(),
                        jobDescriptionSkills
                );

        ResumeCompletenessResult completenessResult =
                resumeCompletenessChecker.check(resumeContent);

        int overallScore =
                scoreCalculator.calculateOverallScore(
                        skillMatchResult,
                        completenessResult
                );

        List<String> recommendations =
                recommendationGenerator.generate(
                        skillMatchResult,
                        completenessResult
                );

        return AtsAnalysisResult.builder()
                .overallScore(overallScore)
                .matchedSkills(skillMatchResult.getMatchedSkills())
                .missingSkills(skillMatchResult.getMissingSkills())
                .extraSkills(skillMatchResult.getExtraSkills())
                .recommendations(recommendations)
                .build();
    }
}
