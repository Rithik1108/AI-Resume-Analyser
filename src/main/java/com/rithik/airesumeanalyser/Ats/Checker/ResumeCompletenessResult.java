package com.rithik.airesumeanalyser.Ats.Checker;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class ResumeCompletenessResult {

    private boolean hasSkills;

    private boolean hasEducation;

    private boolean hasExperience;

    private boolean hasProjects;

    private boolean hasCertifications;

}