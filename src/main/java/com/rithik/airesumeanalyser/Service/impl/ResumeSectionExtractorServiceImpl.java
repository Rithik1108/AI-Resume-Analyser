package com.rithik.airesumeanalyser.Service.impl;

import com.rithik.airesumeanalyser.Enums.ResumeSectionType;
import com.rithik.airesumeanalyser.Service.ResumeSectionExtractorService;
import com.rithik.airesumeanalyser.Util.ResumeSections;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ResumeSectionExtractorServiceImpl
        implements ResumeSectionExtractorService {

    @Override
    public ResumeSections extractSections(String rawText) {

        if (rawText == null || rawText.isBlank()) {
            return ResumeSections.builder().build();
        }

        List<String> skills = new ArrayList<>();
        List<String> education = new ArrayList<>();
        List<String> experience = new ArrayList<>();
        List<String> projects = new ArrayList<>();
        List<String> certifications = new ArrayList<>();

        ResumeSectionType currentSection = ResumeSectionType.NONE;

        String[] lines = rawText.split("\\R");

        for (String line : lines) {

            line = cleanLine(line);

            if (line.isEmpty()) {
                continue;
            }

            ResumeSectionType detectedSection = identifySection(line);

            if (detectedSection != ResumeSectionType.NONE) {
                currentSection = detectedSection;
                continue;
            }

            switch (currentSection) {

                case SKILLS -> skills.add(line);

                case EDUCATION -> education.add(line);

                case EXPERIENCE -> experience.add(line);

                case PROJECTS -> projects.add(line);

                case CERTIFICATIONS -> certifications.add(line);

                default -> {
                    // Ignore text before the first recognized heading.
                }
            }
        }

        return ResumeSections.builder()
                .skills(skills)
                .education(education)
                .experience(experience)
                .projects(projects)
                .certifications(certifications)
                .build();
    }

    private ResumeSectionType identifySection(String line) {

        if (line == null || line.isBlank()) {
            return ResumeSectionType.NONE;
        }

        String normalized = line
                .trim()
                .toLowerCase()
                .replace(":", "")
                .replace("-", "");

        return switch (normalized) {

            // Skills
            case "skills",
                 "technical skills",
                 "core competencies",
                 "core skills",
                 "technical competencies",
                 "tech stack"
                    -> ResumeSectionType.SKILLS;

            // Education
            case "education",
                 "academic background",
                 "academic qualifications",
                 "qualifications"
                    -> ResumeSectionType.EDUCATION;

            // Experience
            case "experience",
                 "work experience",
                 "professional experience",
                 "employment history"
                    -> ResumeSectionType.EXPERIENCE;

            // Projects
            case "projects",
                 "academic projects",
                 "personal projects"
                    -> ResumeSectionType.PROJECTS;

            // Certifications
            case "certifications",
                 "certificates",
                 "licenses"
                    -> ResumeSectionType.CERTIFICATIONS;

            default -> ResumeSectionType.NONE;
        };
    }

    private String cleanLine(String line) {

        return line
                .trim()
                .replaceFirst("^[•*\\-]+\\s*", "")
                .replaceAll("\\s+", " ");
    }

}

