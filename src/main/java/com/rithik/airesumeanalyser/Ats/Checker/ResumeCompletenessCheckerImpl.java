package com.rithik.airesumeanalyser.Ats.Checker;

import com.rithik.airesumeanalyser.Entity.ResumeContent;
import org.springframework.stereotype.Component;

@Component
public class ResumeCompletenessCheckerImpl
        implements ResumeCompletenessChecker {

    @Override
    public ResumeCompletenessResult check(ResumeContent resumeContent) {

        boolean hasSkills =
                resumeContent.getSkills() != null &&
                        !resumeContent.getSkills().isEmpty();

        boolean hasEducation =
                resumeContent.getEducation() != null &&
                        !resumeContent.getEducation().isEmpty();

        boolean hasExperience =
                resumeContent.getExperience() != null &&
                        !resumeContent.getExperience().isEmpty();

        boolean hasProjects =
                resumeContent.getProjects() != null &&
                        !resumeContent.getProjects().isEmpty();

        boolean hasCertifications =
                resumeContent.getCertifications() != null &&
                        !resumeContent.getCertifications().isEmpty();

        return ResumeCompletenessResult.builder()
                .hasSkills(hasSkills)
                .hasEducation(hasEducation)
                .hasExperience(hasExperience)
                .hasProjects(hasProjects)
                .hasCertifications(hasCertifications)
                .build();
    }
}