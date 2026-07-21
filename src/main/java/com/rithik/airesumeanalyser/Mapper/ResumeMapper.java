package com.rithik.airesumeanalyser.Mapper;

import com.rithik.airesumeanalyser.Dto.response.ResumeResponse;
import com.rithik.airesumeanalyser.Entity.Resume;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ResumeMapper {

    public ResumeResponse toResponse(Resume resume) {

        if(resume == null) return null;

        return ResumeResponse.builder()
                .id(resume.getId())
                .title(resume.getTitle())
                .originalFileName(resume.getOriginalFileName())
                .storedFileName(resume.getStoredFileName())
                .fileType(resume.getFileType())
                .fileSize(resume.getFileSize())
                .parsingStatus(resume.getParsingStatus())
                .latestAnalysisDate(resume.getLatestAnalysisDate())
                .createdAt(resume.getCreatedAt())
                .updatedAt(resume.getUpdatedAt())
                .build();
    }

    public List<ResumeResponse> toResponseList(List<Resume> resumes) {
        return resumes.stream()
                .map(this::toResponse)
                .toList();
    }
}
