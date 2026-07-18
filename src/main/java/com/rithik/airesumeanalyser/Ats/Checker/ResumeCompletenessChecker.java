package com.rithik.airesumeanalyser.Ats.Checker;

import com.rithik.airesumeanalyser.Entity.ResumeContent;

public interface ResumeCompletenessChecker {

    ResumeCompletenessResult check(
            ResumeContent resumeContent
    );

}