package com.rithik.airesumeanalyser.Service.impl;

import com.rithik.airesumeanalyser.Entity.JobDescription;
import com.rithik.airesumeanalyser.Exception.ResourceNotFoundException;
import com.rithik.airesumeanalyser.Repository.JobDescriptionRepository;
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

    @Override
    public JobDescription createJobDescription(JobDescription jobDescription) {
        return jobDescriptionRepository.save(jobDescription);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<JobDescription> getJobDescriptionById(Long id) {
        return jobDescriptionRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobDescription> getAllJobDescriptions() {
        return jobDescriptionRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobDescription> getJobDescriptionsByUserId(Long userId) {
        return jobDescriptionRepository.findByUserId(userId);
    }

    @Override
    public JobDescription updateJobDescription(Long id, JobDescription updatedJobDescription) {

        JobDescription existingJobDescription = jobDescriptionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Job Description not found with id: " + id
                        )
                );

        // Business methods will be added later.

        return jobDescriptionRepository.save(existingJobDescription);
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