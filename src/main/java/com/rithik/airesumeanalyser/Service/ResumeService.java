package com.rithik.airesumeanalyser.Service;

import com.rithik.airesumeanalyser.Entity.Resume;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

public interface ResumeService {

    Resume uploadResume(Long userId, String title, MultipartFile file);

    Resume createResume(Long userId, Resume resume);

    Optional<Resume> getResumeById(Long id);

    List<Resume> getAllResumes();

    List<Resume> getResumesByUserId(Long userId);

    Resume updateResume(Long id, Resume updatedResume);

    void deleteResume(Long id);
}