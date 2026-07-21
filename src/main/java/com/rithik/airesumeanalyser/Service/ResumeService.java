package com.rithik.airesumeanalyser.Service;

import com.rithik.airesumeanalyser.Dto.response.ResumeResponse;
import com.rithik.airesumeanalyser.Entity.Resume;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

public interface ResumeService {

    ResumeResponse uploadResume(Long userId, String title, MultipartFile file);

    ResumeResponse createResume(Long userId, Resume resume);

    ResumeResponse getResumeById(Long id);

    List<ResumeResponse> getAllResumes();

    List<ResumeResponse> getResumesByUserId(Long userId);

    ResumeResponse updateResume(Long id, Resume updatedResume);

    void deleteResume(Long id);
}