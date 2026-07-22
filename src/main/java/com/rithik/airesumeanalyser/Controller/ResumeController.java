package com.rithik.airesumeanalyser.Controller;

import com.rithik.airesumeanalyser.Dto.response.ResumeResponse;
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

    @PostMapping("/resumes")
    public ResponseEntity<ResumeResponse> createResume(
            @RequestBody Resume resume
    ) {

        // We will associate the User in the next step.
        // For now this endpoint is only the controller.

        ResumeResponse createdResume = resumeService.createResume(resume);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdResume);
    }

    @PostMapping("/resumes/upload")
    public ResponseEntity<ResumeResponse> uploadResume(
            @RequestParam("title") String title,
            @RequestParam("file") MultipartFile file
    ) {

        ResumeResponse uploadedResume = resumeService.uploadResume(
                title,
                file
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(uploadedResume);
    }

    @GetMapping("/resumes")
    public ResponseEntity<List<ResumeResponse>> getCurrentUserResumes() {

        return ResponseEntity.ok(
                resumeService.getCurrentUserResumes()
        );
    }

    @GetMapping("/resumes/{id}")
    public ResponseEntity<ResumeResponse> getResumeById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                resumeService.getResumeById(id)
        );
    }


    @PutMapping("/resumes/{id}")
    public ResponseEntity<ResumeResponse> updateResume(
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