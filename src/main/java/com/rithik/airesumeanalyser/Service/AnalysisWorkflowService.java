package com.rithik.airesumeanalyser.Service;

import com.rithik.airesumeanalyser.Entity.Analysis;

public interface AnalysisWorkflowService {

    Analysis analyzeResume(
            Long resumeId,
            Long jobDescriptionId
    );

}