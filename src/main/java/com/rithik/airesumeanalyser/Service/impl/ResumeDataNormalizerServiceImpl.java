package com.rithik.airesumeanalyser.Service.impl;

import com.rithik.airesumeanalyser.Service.ResumeDataNormalizerService;
import com.rithik.airesumeanalyser.Util.ResumeSections;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ResumeDataNormalizerServiceImpl implements ResumeDataNormalizerService {

    @Override
    public ResumeSections normalize(ResumeSections sections) {

        if (sections == null) {
            return ResumeSections.builder().build();
        }

        return ResumeSections.builder()
                .skills(normalizeSkills(sections.getSkills()))
                .education(sections.getEducation())
                .experience(sections.getExperience())
                .projects(sections.getProjects())
                .certifications(sections.getCertifications())
                .build();
    }

    private List<String> normalizeSkills(List<String> skills) {

        if (skills == null || skills.isEmpty()) {
            return List.of();
        }

        Set<String> normalizedSkills = new LinkedHashSet<>();

        for (String line : skills) {

            if (line == null || line.isBlank()) {
                continue;
            }

            // Remove category labels
            line = line.replaceFirst("(?i)^languages\\s*&\\s*core\\s*concepts\\s*:\\s*", "");
            line = line.replaceFirst("(?i)^backend\\s*&\\s*databases\\s*:\\s*", "");
            line = line.replaceFirst("(?i)^tools\\s*&\\s*methodologies\\s*:\\s*", "");

            // Remove known proficiency qualifiers
            line = line.replaceAll(
                    "(?i)\\s*\\((basic|beginner|intermediate|advanced)\\)",
                    ""
            );

            String[] tokens = line.split(",");

            for (String token : tokens) {

                String skill = token.trim();

                if (!skill.isBlank()) {
                    normalizedSkills.add(skill);
                }
            }
        }

        return new ArrayList<>(normalizedSkills);
    }
}