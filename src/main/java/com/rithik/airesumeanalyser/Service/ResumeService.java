package com.rithik.airesumeanalyser.Service;

import com.rithik.airesumeanalyser.Entity.Resume;

import java.util.List;
import java.util.Optional;

public interface ResumeService {

    Resume createResume(Long userId, Resume resume);

    Optional<Resume> getResumeById(Long id);

    List<Resume> getAllResumes();

    List<Resume> getResumesByUserId(Long userId);

    Resume updateResume(Long id, Resume updatedResume);

    void deleteResume(Long id);
}