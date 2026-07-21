package com.rithik.airesumeanalyser.Mapper;

import com.rithik.airesumeanalyser.Dto.response.JobDescriptionResponse;
import com.rithik.airesumeanalyser.Entity.JobDescription;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JobDescriptionMapper {


    public JobDescriptionResponse toResponse(JobDescription jobDescription) {

        if (jobDescription == null) {
            return null;
        }

        return JobDescriptionResponse.builder()
                .id(jobDescription.getId())
                .title(jobDescription.getTitle())
                .company(jobDescription.getCompany())
                .location(jobDescription.getLocation())
                .experienceLevel(jobDescription.getExperienceLevel())
                .description(jobDescription.getDescription())
                .requiredSkills(jobDescription.getRequiredSkills())
                .salaryRange(jobDescription.getSalaryRange())
                .createdAt(jobDescription.getCreatedAt())
                .updatedAt(jobDescription.getUpdatedAt())
                .build();
    }


    public List<JobDescriptionResponse> toResponseList(
            List<JobDescription> jobDescriptions
    ) {
        return jobDescriptions.stream()
                .map(this::toResponse)
                .toList();
    }
}