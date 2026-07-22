package com.rithik.airesumeanalyser.Service.impl;

import com.rithik.airesumeanalyser.Ai.dto.ResumeExtractionResult;
import com.rithik.airesumeanalyser.Ai.service.GeminiExtractionService;
import com.rithik.airesumeanalyser.Dto.response.ResumeResponse;
import com.rithik.airesumeanalyser.Entity.Resume;
import com.rithik.airesumeanalyser.Entity.ResumeContent;
import com.rithik.airesumeanalyser.Entity.User;
import com.rithik.airesumeanalyser.Enums.FileType;
import com.rithik.airesumeanalyser.Exception.InvalidFileException;
import com.rithik.airesumeanalyser.Exception.ResourceNotFoundException;
import com.rithik.airesumeanalyser.Mapper.ResumeMapper;
import com.rithik.airesumeanalyser.Repository.ResumeContentRepository;
import com.rithik.airesumeanalyser.Repository.ResumeRepository;
import com.rithik.airesumeanalyser.Repository.UserRepository;
import com.rithik.airesumeanalyser.Service.*;
import com.rithik.airesumeanalyser.Storage.FileStorageService;
import com.rithik.airesumeanalyser.Util.ResumeSections;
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
    private final FileStorageService fileStorageService;
    private final ResumeParserService resumeParserService;
    private final ResumeContentRepository resumeContentRepository;
    private final GeminiExtractionService geminiExtractionService;
    private final ResumeMapper resumeMapper;
    private final CurrentUserService currentUserService;

    @Value("${app.upload.dir}")
    private String uploadDirectory;

    public ResumeResponse uploadResume(
            String title,
            MultipartFile file
    ){
        User user = currentUserService.getCurrentUser();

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

        resume = resumeRepository.save(resume);

        try {

            resume.markParsingStarted();

            String rawText = resumeParserService.extractText(file);

            ResumeExtractionResult extractionResult =
                    geminiExtractionService.extract(rawText);

            ResumeContent resumeContent =
                    ResumeContent.fromExtractionResult(
                            rawText,
                            extractionResult
                    );

            resume.assignResumeContent(resumeContent);

            resume.markParsingSuccess();

            resumeContentRepository.save(resumeContent);

        } catch (Exception ex) {

            resume.markParsingFailed();

            throw ex;
        }

        resume = resumeRepository.save(resume);

        return resumeMapper.toResponse(resume);
    }

    @Override
    public ResumeResponse createResume(Resume resume) {

        User user = currentUserService.getCurrentUser();

        user.addResume(resume);

        resume = resumeRepository.save(resume);

        return resumeMapper.toResponse(resume);
    }

    @Transactional(readOnly = true)
    public ResumeResponse getResumeById(Long id) {

        User currentUser = currentUserService.getCurrentUser();

        Resume resume = resumeRepository
                .findByIdAndUser(id, currentUser)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Resume not found with id: " + id
                        )
                );

        return resumeMapper.toResponse(resume);
    }


    @Override
    @Transactional(readOnly = true)
    public List<ResumeResponse> getCurrentUserResumes() {

        User currentUser = currentUserService.getCurrentUser();

        return resumeMapper.toResponseList(
                resumeRepository.findByUser(currentUser)
        );
    }

    @Override
    public ResumeResponse updateResume(Long id, Resume updatedResume) {

        User currentUser = currentUserService.getCurrentUser();

        Resume existingResume = resumeRepository
                .findByIdAndUser(id, currentUser)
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

        existingResume = resumeRepository.save(existingResume);

        return resumeMapper.toResponse(existingResume);
    }

    @Override
    public void deleteResume(Long id) {

        User currentUser = currentUserService.getCurrentUser();

        Resume resume = resumeRepository
                .findByIdAndUser(id, currentUser)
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
            case "docx" -> FileType.DOCX;
            default -> throw new InvalidFileException(
                    "Only PDF and DOCX files are supported."
            );
        };
    }
}