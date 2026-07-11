package com.rithik.airesumeanalyser.Service;

import com.rithik.airesumeanalyser.Entity.JobDescription;

import java.util.List;
import java.util.Optional;

public interface JobDescriptionService {

    JobDescription createJobDescription(JobDescription jobDescription);

    Optional<JobDescription> getJobDescriptionById(Long id);

    List<JobDescription> getAllJobDescriptions();

    List<JobDescription> getJobDescriptionsByUserId(Long userId);

    JobDescription updateJobDescription(Long id, JobDescription updatedJobDescription);

    void deleteJobDescription(Long id);
}