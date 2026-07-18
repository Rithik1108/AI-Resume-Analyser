package com.rithik.airesumeanalyser.Ats.Matcher;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class SkillMatcherImpl implements SkillMatcher {

    @Override
    public SkillMatchResult matchSkills(List<String> resumeSkills,
                                        List<String> jobDescriptionSkills) {

        Set<String> normalizedResumeSkills = new HashSet<>();
        Set<String> normalizedJobSkills = new HashSet<>();

        if (resumeSkills != null) {
            resumeSkills.forEach(skill ->
                    normalizedResumeSkills.add(skill.trim().toLowerCase()));
        }

        if (jobDescriptionSkills != null) {
            jobDescriptionSkills.forEach(skill ->
                    normalizedJobSkills.add(skill.trim().toLowerCase()));
        }

        List<String> matchedSkills = new ArrayList<>();
        List<String> missingSkills = new ArrayList<>();
        List<String> extraSkills = new ArrayList<>();

        for (String skill : normalizedJobSkills) {
            if (normalizedResumeSkills.contains(skill)) {
                matchedSkills.add(skill);
            } else {
                missingSkills.add(skill);
            }
        }

        for (String skill : normalizedResumeSkills) {
            if (!normalizedJobSkills.contains(skill)) {
                extraSkills.add(skill);
            }
        }

        return SkillMatchResult.builder()
                .matchedSkills(matchedSkills)
                .missingSkills(missingSkills)
                .extraSkills(extraSkills)
                .build();
    }
}
