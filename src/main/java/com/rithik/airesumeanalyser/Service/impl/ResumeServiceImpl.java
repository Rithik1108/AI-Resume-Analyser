package com.rithik.airesumeanalyser.Service.impl;

import com.rithik.airesumeanalyser.Entity.Resume;
import com.rithik.airesumeanalyser.Entity.User;
import com.rithik.airesumeanalyser.Enums.FileType;
import com.rithik.airesumeanalyser.Exception.InvalidFileException;
import com.rithik.airesumeanalyser.Exception.ResourceNotFoundException;
import com.rithik.airesumeanalyser.Repository.ResumeRepository;
import com.rithik.airesumeanalyser.Repository.UserRepository;
import com.rithik.airesumeanalyser.Service.ResumeService;
import com.rithik.airesumeanalyser.Storage.FileStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository resumeRepository;
    private final UserRepository userRepository;
    private final FileStorageService fileStorageService;

    @Value("${app.upload.dir}")
    private String uploadDirectory;

    @Override
    public Resume uploadResume(
            Long userId,
            String title,
            MultipartFile file
    ) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: " + userId
                        )
                );

        String storedFileName = fileStorageService.storeFile(file);

        String originalFileName = file.getOriginalFilename();

        String filePath = uploadDirectory + "/" + storedFileName;

        Long fileSize = file.getSize();

        FileType fileType = determineFileType(originalFileName);

        Resume resume = Resume.create(
                title,
                originalFileName,
                storedFileName,
                filePath,
                fileType,
                fileSize
        );

        user.addResume(resume);

        return resumeRepository.save(resume);
    }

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

    private FileType determineFileType(String fileName) {

        if (fileName == null || !fileName.contains(".")) {
            throw new InvalidFileException("Invalid file name.");
        }

        String extension = fileName.substring(fileName.lastIndexOf('.') + 1)
                .toLowerCase();

        return switch (extension) {
            case "pdf" -> FileType.PDF;
            case "doc" -> FileType.DOC;
            case "docx" -> FileType.DOCX;
            default -> throw new InvalidFileException(
                    "Only PDF, DOC and DOCX files are supported."
            );
        };
    }
}