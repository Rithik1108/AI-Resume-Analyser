package com.rithik.airesumeanalyser.Dto.response;

import com.rithik.airesumeanalyser.Enums.FileType;
import com.rithik.airesumeanalyser.Enums.ParsingStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResumeResponse {

    private Long id;

    private String title;

    private String originalFileName;

    private String storedFileName;

    private FileType fileType;

    private Long fileSize;

    private ParsingStatus parsingStatus;

    private LocalDateTime latestAnalysisDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}