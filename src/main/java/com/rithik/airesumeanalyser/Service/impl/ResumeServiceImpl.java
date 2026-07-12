package com.rithik.airesumeanalyser.Service.impl;

import com.rithik.airesumeanalyser.Entity.Resume;
import com.rithik.airesumeanalyser.Entity.User;
import com.rithik.airesumeanalyser.Exception.ResourceNotFoundException;
import com.rithik.airesumeanalyser.Repository.ResumeRepository;
import com.rithik.airesumeanalyser.Repository.UserRepository;
import com.rithik.airesumeanalyser.Service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository resumeRepository;
    private final UserRepository userRepository;

    @Override
    public Resume createResume(Long userId, Resume resume) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: " + userId
                        )
                );

        user.addResume(resume);

        return resumeRepository.save(resume);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Resume> getResumeById(Long id) {
        return resumeRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Resume> getAllResumes() {
        return resumeRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Resume> getResumesByUserId(Long userId) {
        return resumeRepository.findByUserId(userId);
    }

    @Override
    public Resume updateResume(Long id, Resume updatedResume) {

        Resume existingResume = resumeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Resume not found with id: " + id
                        )
                );

        /*
         * We will update fields here after adding
         * business methods to the Resume entity.
         */

        existingResume.updateMetadata(
                updatedResume.getTitle(),
                updatedResume.getOriginalFileName(),
                updatedResume.getStoredFileName(),
                updatedResume.getFilePath(),
                updatedResume.getFileType(),
                updatedResume.getFileSize()
        );

        return resumeRepository.save(existingResume);
    }

    @Override
    public void deleteResume(Long id) {

        Resume resume = resumeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Resume not found with id: " + id
                        )
                );

        resumeRepository.delete(resume);
    }
}