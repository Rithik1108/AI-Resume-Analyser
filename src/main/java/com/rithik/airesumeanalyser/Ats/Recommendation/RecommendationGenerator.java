package com.rithik.airesumeanalyser.Ats.Recommendation;

import com.rithik.airesumeanalyser.Ats.Checker.ResumeCompletenessResult;
import com.rithik.airesumeanalyser.Ats.Matcher.SkillMatchResult;

import java.util.List;

public interface RecommendationGenerator {

    List<String> generate(
            SkillMatchResult skillMatchResult,
            ResumeCompletenessResult completenessResult
    );

}