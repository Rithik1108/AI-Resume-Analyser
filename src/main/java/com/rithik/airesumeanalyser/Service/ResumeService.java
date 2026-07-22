package com.rithik.airesumeanalyser.Service;

import com.rithik.airesumeanalyser.Dto.response.ResumeResponse;
import com.rithik.airesumeanalyser.Entity.Resume;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

public interface ResumeService {

    ResumeResponse uploadResume(
            String title,
            MultipartFile file
    );

    ResumeResponse createResume(Resume resume);

    ResumeResponse getResumeById(Long id);

    List<ResumeResponse> getCurrentUserResumes();

    ResumeResponse updateResume(Long id, Resume updatedResume);

    void deleteResume(Long id);
}