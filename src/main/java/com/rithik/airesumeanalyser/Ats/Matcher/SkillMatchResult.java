package com.rithik.airesumeanalyser.Ats.Matcher;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SkillMatchResult {

    private List<String> matchedSkills;

    private List<String> missingSkills;

    private List<String> extraSkills;
}