package com.rithik.airesumeanalyser.Service.impl;

import com.rithik.airesumeanalyser.Ats.AtsAnalysisResult;
import com.rithik.airesumeanalyser.Ats.Engine.AtsEngine;
import com.rithik.airesumeanalyser.Entity.Analysis;
import com.rithik.airesumeanalyser.Entity.JobDescription;
import com.rithik.airesumeanalyser.Entity.Resume;
import com.rithik.airesumeanalyser.Entity.ResumeContent;
import com.rithik.airesumeanalyser.Exception.ResourceNotFoundException;
import com.rithik.airesumeanalyser.Repository.AnalysisRepository;
import com.rithik.airesumeanalyser.Repository.JobDescriptionRepository;
import com.rithik.airesumeanalyser.Repository.ResumeRepository;
import com.rithik.airesumeanalyser.Service.AnalysisService;
import com.rithik.airesumeanalyser.Service.AnalysisWorkflowService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@Transactional
@RequiredArgsConstructor
public class AnalysisWorkflowServiceImpl implements AnalysisWorkflowService {

    private final ResumeRepository resumeRepository;
    private final JobDescriptionRepository jobDescriptionRepository;
    private final AtsEngine atsEngine;
    private final AnalysisService analysisService;
    private final AnalysisRepository analysisRepository;

    @Override
    public Analysis analyzeResume(Long resumeId, Long jobDescriptionId) {

        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Resume not found with id: " + resumeId
                        )
                );

        JobDescription jobDescription = jobDescriptionRepository.findById(jobDescriptionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Job Description not found with id: " + jobDescriptionId
                        )
                );

        ResumeContent resumeContent = resume.getResumeContent();

        if (resumeContent == null) {
            throw new IllegalStateException(
                    "Resume has not been parsed yet."
            );
        }

        AtsAnalysisResult atsResult = atsEngine.analyze(
                resumeContent,
                jobDescription.getRequiredSkills()
        );

        Analysis analysis = Analysis.create(
                BigDecimal.valueOf(atsResult.getOverallScore()),
                atsResult.getMatchedSkills(),
                atsResult.getMissingSkills(),
                null,
                null,
                String.join(System.lineSeparator(), atsResult.getRecommendations()),
                null,
                null,
                LocalDateTime.now()
        );

        resume.addAnalysis(analysis);
        jobDescription.addAnalysis(analysis);

        return analysisService.createAnalysis(analysis);
    }
}
