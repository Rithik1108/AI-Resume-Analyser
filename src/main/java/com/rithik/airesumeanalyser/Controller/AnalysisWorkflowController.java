package com.rithik.airesumeanalyser.Controller;

import com.rithik.airesumeanalyser.Entity.Analysis;
import com.rithik.airesumeanalyser.Service.AnalysisWorkflowService;
import com.rithik.airesumeanalyser.Dto.request.AnalysisRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/analysis")
@RequiredArgsConstructor
public class AnalysisWorkflowController {

    private final AnalysisWorkflowService analysisWorkflowService;

    @PostMapping("/run")
    public ResponseEntity<Analysis> runAnalysis(
            @RequestBody AnalysisRequest request) {

        Analysis analysis = analysisWorkflowService.analyzeResume(
                request.getResumeId(),
                request.getJobDescriptionId()
        );

        return ResponseEntity.ok(analysis);
    }
}