package com.rithik.airesumeanalyser.Service.impl;

import com.rithik.airesumeanalyser.Entity.Analysis;
import com.rithik.airesumeanalyser.Exception.ResourceNotFoundException;
import com.rithik.airesumeanalyser.Repository.AnalysisRepository;
import com.rithik.airesumeanalyser.Service.AnalysisService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class AnalysisServiceImpl implements AnalysisService {

    private final AnalysisRepository analysisRepository;

    @Override
    public Analysis createAnalysis(Analysis analysis) {
        return analysisRepository.save(analysis);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Analysis> getAnalysisById(Long id) {
        return analysisRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Analysis> getAllAnalyses() {
        return analysisRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Analysis> getAnalysesByResumeId(Long resumeId) {
        return analysisRepository.findByResumeId(resumeId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Analysis> getAnalysesByJobDescriptionId(Long jobDescriptionId) {
        return analysisRepository.findByJobDescriptionId(jobDescriptionId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Analysis> getAnalysesByResumeAndJobDescription(
            Long resumeId,
            Long jobDescriptionId
    ) {
        return analysisRepository.findByResumeIdAndJobDescriptionId(
                resumeId,
                jobDescriptionId
        );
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
