package com.rithik.airesumeanalyser.Controller;

import com.rithik.airesumeanalyser.Dto.request.AnalysisRequest;
import com.rithik.airesumeanalyser.Dto.response.AnalysisResponse;
import com.rithik.airesumeanalyser.Service.AnalysisService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/analyses")
@RequiredArgsConstructor
public class AnalysisController {

    private final AnalysisService analysisService;

    @PostMapping("/run")
    public ResponseEntity<AnalysisResponse> runAnalysis(
            @RequestBody AnalysisRequest request) {

        AnalysisResponse response = analysisService.runAnalysis(
                request.getResumeId(),
                request.getJobDescriptionId()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<AnalysisResponse>> getAllAnalyses() {

        return ResponseEntity.ok(
                analysisService.getAllAnalyses()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnalysisResponse> getAnalysisById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                analysisService.getAnalysisById(id)
        );
    }

    @GetMapping("/resume/{resumeId}")
    public ResponseEntity<List<AnalysisResponse>> getAnalysesByResume(
            @PathVariable Long resumeId
    ) {

        return ResponseEntity.ok(
                analysisService.getAnalysesByResumeId(resumeId)
        );
    }

    @GetMapping("/job-description/{jobDescriptionId}")
    public ResponseEntity<List<AnalysisResponse>> getAnalysesByJobDescription(
            @PathVariable Long jobDescriptionId
    ) {

        return ResponseEntity.ok(
                analysisService.getAnalysesByJobDescriptionId(jobDescriptionId)
        );
    }

    @GetMapping("/resume/{resumeId}/job-description/{jobDescriptionId}")
    public ResponseEntity<List<AnalysisResponse>> getAnalysesByResumeAndJobDescription(
            @PathVariable Long resumeId,
            @PathVariable Long jobDescriptionId
    ) {

        return ResponseEntity.ok(
                analysisService.getAnalysesByResumeAndJobDescription(
                        resumeId,
                        jobDescriptionId
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAnalysis(
            @PathVariable Long id
    ) {

        analysisService.deleteAnalysis(id);

        return ResponseEntity.noContent().build();
    }
}