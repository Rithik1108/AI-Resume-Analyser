package com.rithik.airesumeanalyser.Dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class JobDescriptionRequest {

    @NotBlank
    @Size(max = 150)
    private String title;

    @NotBlank
    @Size(max = 150)
    private String company;

    @Size(max = 100)
    private String location;

    @Size(max = 50)
    private String experienceLevel;

    @NotBlank
    private String description;

    @Size(max = 100)
    private String salaryRange;
}