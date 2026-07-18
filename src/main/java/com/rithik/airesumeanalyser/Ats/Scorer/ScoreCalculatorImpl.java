package com.rithik.airesumeanalyser.Ats.Scorer;

import com.rithik.airesumeanalyser.Ats.Checker.ResumeCompletenessResult;
import com.rithik.airesumeanalyser.Ats.Matcher.SkillMatchResult;
import org.springframework.stereotype.Component;

@Component
public class ScoreCalculatorImpl implements ScoreCalculator {

    @Override
    public int calculateOverallScore(
            SkillMatchResult skillMatchResult,
            ResumeCompletenessResult completenessResult) {

        int matched = skillMatchResult.getMatchedSkills().size();
        int missing = skillMatchResult.getMissingSkills().size();

        int totalRequired = matched + missing;

        int skillScore = 80;

        if (totalRequired != 0) {
            skillScore = (matched * 80) / totalRequired;
        }

        int completenessScore = 0;

        if (completenessResult.isHasSkills()) completenessScore += 4;
        if (completenessResult.isHasEducation()) completenessScore += 4;
        if (completenessResult.isHasExperience()) completenessScore += 4;
        if (completenessResult.isHasProjects()) completenessScore += 4;
        if (completenessResult.isHasCertifications()) completenessScore += 4;

        return skillScore + completenessScore;
    }
}