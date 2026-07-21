package com.rithik.airesumeanalyser.Ai.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobDescriptionExtractionResult {

    @Builder.Default
    private List<String> requiredSkills = new ArrayList<>();

    @Builder.Default
    private List<String> preferredSkills = new ArrayList<>();

    @Builder.Default
    private List<String> educationRequirements = new ArrayList<>();

    @Builder.Default
    private List<String> experienceRequirements = new ArrayList<>();

    @Builder.Default
    private List<String> responsibilities = new ArrayList<>();

}