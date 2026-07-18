package com.rithik.airesumeanalyser.Ats.Engine;

import com.rithik.airesumeanalyser.Ats.AtsAnalysisResult;
import com.rithik.airesumeanalyser.Entity.ResumeContent;

import java.util.List;

public interface AtsEngine {

    AtsAnalysisResult analyze(
            ResumeContent resumeContent,
            List<String> jobDescriptionSkills
    );
}
