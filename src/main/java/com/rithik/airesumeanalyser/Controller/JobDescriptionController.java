package com.rithik.airesumeanalyser.Controller;

import com.rithik.airesumeanalyser.Dto.request.JobDescriptionRequest;
import com.rithik.airesumeanalyser.Dto.response.JobDescriptionResponse;
import com.rithik.airesumeanalyser.Entity.JobDescription;
import com.rithik.airesumeanalyser.Service.JobDescriptionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class JobDescriptionController {

    private final JobDescriptionService jobDescriptionService;


    @PostMapping("/users/{userId}/job-descriptions")
    public ResponseEntity<JobDescriptionResponse> createJobDescription(
            @PathVariable Long userId,
            @Valid @RequestBody JobDescriptionRequest request
    ) {

        JobDescriptionResponse jobDescriptionResponse =
                jobDescriptionService.createJobDescription(
                        userId,
                        request
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(jobDescriptionResponse);
    }

    @GetMapping("/job-descriptions")
    public ResponseEntity<List<JobDescriptionResponse>> getAllJobDescriptions() {

        return ResponseEntity.ok(
                jobDescriptionService.getAllJobDescriptions()
        );
    }
    @GetMapping("/job-descriptions/{id}")
    public ResponseEntity<JobDescriptionResponse> getJobDescriptionById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                jobDescriptionService.getJobDescriptionById(id)
        );
    }

    @GetMapping("/users/{userId}/job-descriptions")
    public ResponseEntity<List<JobDescriptionResponse>> getJobDescriptionsByUser(
            @PathVariable Long userId
    ) {

        return ResponseEntity.ok(
                jobDescriptionService.getJobDescriptionsByUserId(userId)
        );
    }
    @PutMapping("/job-descriptions/{id}")
    public ResponseEntity<JobDescriptionResponse> updateJobDescription(
            @PathVariable Long id,
            @RequestBody JobDescription jobDescription
    ) {

        return ResponseEntity.ok(
                jobDescriptionService.updateJobDescription(id, jobDescription)
        );
    }
    @DeleteMapping("/job-descriptions/{id}")
    public ResponseEntity<Void> deleteJobDescription(
            @PathVariable Long id
    ) {

        jobDescriptionService.deleteJobDescription(id);

        return ResponseEntity.noContent().build();
    }
}
