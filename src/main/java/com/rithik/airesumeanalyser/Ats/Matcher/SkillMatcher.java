package com.rithik.airesumeanalyser.Ats.Matcher;

import java.util.List;

public interface SkillMatcher {

    SkillMatchResult matchSkills(
            List<String> resumeSkills,
            List<String> jobDescriptionSkills
    );
}
