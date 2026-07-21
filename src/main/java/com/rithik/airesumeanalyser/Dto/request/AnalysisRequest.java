package com.rithik.airesumeanalyser.Dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AnalysisRequest {

    @NotNull
    private Long resumeId;

    @NotNull
    private Long jobDescriptionId;

}