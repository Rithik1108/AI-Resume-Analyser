package com.rithik.airesumeanalyser.Dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnalysisRequest {

    private Long resumeId;

    private Long jobDescriptionId;

}