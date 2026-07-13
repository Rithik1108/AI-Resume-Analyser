package com.rithik.airesumeanalyser.Controller;

import com.rithik.airesumeanalyser.Entity.Resume;
import com.rithik.airesumeanalyser.Exception.ResourceNotFoundException;
import com.rithik.airesumeanalyser.Service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService resumeService;

    @PostMapping("/users/{userId}/resumes")
    public ResponseEntity<Resume> createResume(
            @PathVariable Long userId,
            @RequestBody Resume resume
    ) {

        // We will associate the User in the next step.
        // For now this endpoint is only the controller.

        Resume createdResume = resumeService.createResume(userId,resume);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdResume);
    }

    @PostMapping("/users/{userId}/resumes/upload")
    public ResponseEntity<Resume> uploadResume(
            @PathVariable Long userId,
            @RequestParam("title") String title,
            @RequestParam("file") MultipartFile file
    ) {

        Resume uploadedResume = resumeService.uploadResume(
                userId,
                title,
                file
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(uploadedResume);
    }

    @GetMapping("/resumes")
    public ResponseEntity<List<Resume>> getAllResumes() {

        return ResponseEntity.ok(
                resumeService.getAllResumes()
        );
    }

    @GetMapping("/resumes/{id}")
    public ResponseEntity<Resume> getResumeById(
            @PathVariable Long id
    ) {

        Resume resume = resumeService.getResumeById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Resume not found with id: " + id
                        )
                );

        return ResponseEntity.ok(resume);
    }

    @GetMapping("/users/{userId}/resumes")
    public ResponseEntity<List<Resume>> getResumesByUser(
            @PathVariable Long userId
    ) {

        return ResponseEntity.ok(
                resumeService.getResumesByUserId(userId)
        );
    }

    @PutMapping("/resumes/{id}")
    public ResponseEntity<Resume> updateResume(
            @PathVariable Long id,
            @RequestBody Resume resume
    ) {

        return ResponseEntity.ok(
                resumeService.updateResume(id, resume)
        );
    }

    @DeleteMapping("/resumes/{id}")
    public ResponseEntity<Void> deleteResume(
            @PathVariable Long id
    ) {

        resumeService.deleteResume(id);

        return ResponseEntity.noContent().build();
    }
}