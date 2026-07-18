package com.rithik.airesumeanalyser.Ats.Recommendation;

import com.rithik.airesumeanalyser.Ats.Checker.ResumeCompletenessResult;
import com.rithik.airesumeanalyser.Ats.Matcher.SkillMatchResult;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class RecommendationGeneratorImpl
        implements RecommendationGenerator {

    @Override
    public List<String> generate(
            SkillMatchResult skillMatchResult,
            ResumeCompletenessResult completenessResult) {

        List<String> recommendations = new ArrayList<>();

        if (!skillMatchResult.getMissingSkills().isEmpty()) {
            recommendations.add(
                    "Add missing skills: "
                            + String.join(", ", skillMatchResult.getMissingSkills())
            );
        }

        if (!completenessResult.isHasProjects()) {
            recommendations.add("Add a Projects section.");
        }

        if (!completenessResult.isHasExperience()) {
            recommendations.add("Add an Experience section.");
        }

        if (!completenessResult.isHasEducation()) {
            recommendations.add("Add an Education section.");
        }

        if (!completenessResult.isHasSkills()) {
            recommendations.add("Add a Skills section.");
        }

        return recommendations;
    }
}