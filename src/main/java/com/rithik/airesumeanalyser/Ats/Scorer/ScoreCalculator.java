package com.rithik.airesumeanalyser.Ats.Scorer;

import com.rithik.airesumeanalyser.Ats.Checker.ResumeCompletenessResult;
import com.rithik.airesumeanalyser.Ats.Matcher.SkillMatchResult;

public interface ScoreCalculator {

    int calculateOverallScore(
            SkillMatchResult skillMatchResult,
            ResumeCompletenessResult completenessResult
    );
}
