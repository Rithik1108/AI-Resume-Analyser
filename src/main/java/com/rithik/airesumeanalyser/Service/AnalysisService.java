package com.rithik.airesumeanalyser.Service;

import com.rithik.airesumeanalyser.Dto.request.AnalysisRequest;
import com.rithik.airesumeanalyser.Dto.response.AnalysisResponse;

import java.util.List;

public interface AnalysisService {

    AnalysisResponse createAnalysis(AnalysisRequest request);

    AnalysisResponse runAnalysis(Long resumeId,
                                 Long jobDescriptionId);

    AnalysisResponse getAnalysisById(Long id);

    List<AnalysisResponse> getAllAnalyses();

    List<AnalysisResponse> getAnalysesByResumeId(Long resumeId);

    List<AnalysisResponse> getAnalysesByJobDescriptionId(Long jobDescriptionId);

    List<AnalysisResponse> getAnalysesByResumeAndJobDescription(
            Long resumeId,
            Long jobDescriptionId
    );

    void deleteAnalysis(Long id);
}