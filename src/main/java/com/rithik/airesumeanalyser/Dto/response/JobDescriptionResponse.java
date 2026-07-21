package com.rithik.airesumeanalyser.Dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobDescriptionResponse {

    private Long id;

    private String title;

    private String company;

    private String location;

    private String experienceLevel;

    private String description;

    private List<String> requiredSkills;

    private String salaryRange;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}