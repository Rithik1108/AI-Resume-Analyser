package com.rithik.airesumeanalyser.Service;

import com.rithik.airesumeanalyser.Dto.request.JobDescriptionRequest;
import com.rithik.airesumeanalyser.Dto.response.JobDescriptionResponse;
import com.rithik.airesumeanalyser.Entity.JobDescription;

import java.util.List;
import java.util.Optional;

public interface JobDescriptionService {

    JobDescriptionResponse createJobDescription(
            Long userId,
            JobDescriptionRequest request
    );

    JobDescriptionResponse getJobDescriptionById(Long id);

    List<JobDescriptionResponse> getAllJobDescriptions();

    List<JobDescriptionResponse> getJobDescriptionsByUserId(Long userId);

    JobDescriptionResponse updateJobDescription(Long id, JobDescription updatedJobDescription);

    void deleteJobDescription(Long id);
}