package com.rithik.airesumeanalyser.Service.impl;

import com.rithik.airesumeanalyser.Ai.dto.AnalysisFeedbackResult;
import com.rithik.airesumeanalyser.Ai.service.GeminiAnalysisFeedbackService;
import com.rithik.airesumeanalyser.Ats.Engine.AtsEngine;
import com.rithik.airesumeanalyser.Dto.request.AnalysisRequest;
import com.rithik.airesumeanalyser.Dto.response.AnalysisResponse;
import com.rithik.airesumeanalyser.Entity.*;
import com.rithik.airesumeanalyser.Exception.ResourceNotFoundException;
import com.rithik.airesumeanalyser.Mapper.AnalysisMapper;
import com.rithik.airesumeanalyser.Repository.AnalysisRepository;
import com.rithik.airesumeanalyser.Repository.JobDescriptionRepository;
import com.rithik.airesumeanalyser.Repository.ResumeRepository;
import com.rithik.airesumeanalyser.Service.AnalysisService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class AnalysisServiceImpl implements AnalysisService {

    private final AnalysisRepository analysisRepository;
    private final AnalysisMapper analysisMapper;
    private final ResumeRepository resumeRepository;
    private final JobDescriptionRepository jobDescriptionRepository;

    //private final AtsEngine atsEngine;

    private final GeminiAnalysisFeedbackService geminiAnalysisFeedbackService;

    @Override
    public AnalysisResponse createAnalysis(AnalysisRequest request) {
        throw new UnsupportedOperationException(
                "Analysis workflow has not been implemented yet."
        );
    }

    @Override
    public AnalysisResponse runAnalysis(Long resumeId, Long jobDescriptionId) {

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

        JobDescriptionContent jobDescriptionContent =
                jobDescription.getJobDescriptionContent();

        if (jobDescriptionContent == null) {
            throw new IllegalStateException(
                    "Job Description has not been processed yet."
            );
        }

        AnalysisFeedbackResult feedback =
                geminiAnalysisFeedbackService.generateFeedback(
                        resumeContent.getRawText(),
                        jobDescriptionContent.getRawText()
                );

        Analysis analysis = Analysis.create(
                BigDecimal.ZERO,
                List.of(),
                List.of(),
                feedback.getStrengths(),
                feedback.getWeaknesses(),
                feedback.getSuggestions(),
                "Gemini",
                "v1",
                LocalDateTime.now()
        );

        resume.addAnalysis(analysis);
        jobDescription.addAnalysis(analysis);

        Analysis savedAnalysis = analysisRepository.save(analysis);

        return analysisMapper.toResponse(savedAnalysis);
    }

    @Override
    @Transactional(readOnly = true)
    public AnalysisResponse getAnalysisById(Long id) {

        Analysis analysis = analysisRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Analysis not found with id: " + id
                        )
                );

        return analysisMapper.toResponse(analysis);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AnalysisResponse> getAllAnalyses() {

        return analysisRepository.findAll()
                .stream()
                .map(analysisMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AnalysisResponse> getAnalysesByResumeId(Long resumeId) {

        return analysisRepository.findByResumeId(resumeId)
                .stream()
                .map(analysisMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AnalysisResponse> getAnalysesByJobDescriptionId(Long jobDescriptionId) {

        return analysisRepository.findByJobDescriptionId(jobDescriptionId)
                .stream()
                .map(analysisMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AnalysisResponse> getAnalysesByResumeAndJobDescription(
            Long resumeId,
            Long jobDescriptionId
    ) {

        return analysisRepository
                .findByResumeIdAndJobDescriptionId(resumeId, jobDescriptionId)
                .stream()
                .map(analysisMapper::toResponse)
                .toList();
    }

    @Override
    public void deleteAnalysis(Long id) {

        Analysis analysis = analysisRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Analysis not found with id: " + id
                        )
                );

        analysisRepository.delete(analysis);
    }
}
