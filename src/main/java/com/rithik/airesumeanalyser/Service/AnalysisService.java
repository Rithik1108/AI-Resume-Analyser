package com.rithik.airesumeanalyser.Service;

import com.rithik.airesumeanalyser.Entity.Analysis;

import java.util.List;
import java.util.Optional;

public interface AnalysisService {

    Analysis createAnalysis(Analysis analysis);

    Optional<Analysis> getAnalysisById(Long id);

    List<Analysis> getAllAnalyses();

    List<Analysis> getAnalysesByResumeId(Long resumeId);

    List<Analysis> getAnalysesByJobDescriptionId(Long jobDescriptionId);

    List<Analysis> getAnalysesByResumeAndJobDescription(
            Long resumeId,
            Long jobDescriptionId
    );

    void deleteAnalysis(Long id);
}
