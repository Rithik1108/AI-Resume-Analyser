package com.rithik.airesumeanalyser.Service.impl;

import com.rithik.airesumeanalyser.Ai.dto.JobDescriptionExtractionResult;
import com.rithik.airesumeanalyser.Ai.service.GeminiJobDescriptionExtractionService;
import com.rithik.airesumeanalyser.Dto.request.JobDescriptionRequest;
import com.rithik.airesumeanalyser.Dto.response.JobDescriptionResponse;
import com.rithik.airesumeanalyser.Entity.JobDescription;
import com.rithik.airesumeanalyser.Entity.JobDescriptionContent;
import com.rithik.airesumeanalyser.Entity.User;
import com.rithik.airesumeanalyser.Exception.ResourceNotFoundException;
import com.rithik.airesumeanalyser.Mapper.JobDescriptionMapper;
import com.rithik.airesumeanalyser.Repository.JobDescriptionContentRepository;
import com.rithik.airesumeanalyser.Repository.JobDescriptionRepository;
import com.rithik.airesumeanalyser.Repository.UserRepository;
import com.rithik.airesumeanalyser.Service.JobDescriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class JobDescriptionServiceImpl implements JobDescriptionService {

    private final JobDescriptionRepository jobDescriptionRepository;
    private final JobDescriptionContentRepository jobDescriptionContentRepository;
    private final UserRepository userRepository;
    private final GeminiJobDescriptionExtractionService geminiJobDescriptionExtractionService;
    private final JobDescriptionMapper jobDescriptionMapper;

    @Override
    public JobDescriptionResponse createJobDescription(
            Long userId,
            JobDescriptionRequest request
    ) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: " + userId
                        )
                );

        JobDescription jobDescription = JobDescription.create(
                request.getTitle(),
                request.getCompany(),
                request.getLocation(),
                request.getExperienceLevel(),
                request.getDescription(),
                null,
                request.getSalaryRange()
        );

        user.addJobDescription(jobDescription);

        jobDescriptionRepository.save(jobDescription);

        JobDescriptionExtractionResult extractionResult =
                geminiJobDescriptionExtractionService.extract(
                        request.getDescription()
                );

        JobDescriptionContent content =
                JobDescriptionContent.fromExtractionResult(
                        request.getDescription(),
                        extractionResult
                );

        jobDescription.assignJobDescriptionContent(content);

        jobDescriptionContentRepository.save(content);

        jobDescription = jobDescriptionRepository.save(jobDescription);

        return jobDescriptionMapper.toResponse(jobDescription);
    }

    @Override
    @Transactional(readOnly = true)
    public JobDescriptionResponse getJobDescriptionById(Long id) {

        JobDescription jobDescription = jobDescriptionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Job Description not found with id: " + id
                        )
                );

        return jobDescriptionMapper.toResponse(jobDescription);
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobDescriptionResponse> getAllJobDescriptions() {
        return jobDescriptionMapper.toResponseList(
                jobDescriptionRepository.findAll()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobDescriptionResponse> getJobDescriptionsByUserId(Long userId) {
        return jobDescriptionMapper.toResponseList(
                jobDescriptionRepository.findByUserId(userId)
        );
    }

    @Override
    public JobDescriptionResponse updateJobDescription(Long id, JobDescription updatedJobDescription) {

        JobDescription existingJobDescription = jobDescriptionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Job Description not found with id: " + id
                        )
                );

        // Business methods will be added later.

        existingJobDescription =
                jobDescriptionRepository.save(existingJobDescription);

        return jobDescriptionMapper.toResponse(existingJobDescription);
    }

    @Override
    public void deleteJobDescription(Long id) {

        JobDescription jobDescription = jobDescriptionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Job Description not found with id: " + id
                        )
                );

        jobDescriptionRepository.delete(jobDescription);
    }
}