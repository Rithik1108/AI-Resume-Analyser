package com.rithik.airesumeanalyser.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.rithik.airesumeanalyser.Enums.FileType;
import com.rithik.airesumeanalyser.Enums.ParsingStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Entity
@Table(name = "resumes")
@Getter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Resume extends BaseEntity {

    // =====================================================
    // Fields
    // =====================================================

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String title;

    @NotBlank
    @Size(max = 255)
    @Column(name = "original_file_name", nullable = false, length = 255)
    private String originalFileName;

    @NotBlank
    @Size(max = 255)
    @Column(name = "stored_file_name", nullable = false, unique = true, length = 255)
    private String storedFileName;

    @NotBlank
    @Size(max = 500)
    @Column(name = "file_path", nullable = false, length = 500)
    private String filePath;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "file_type", nullable = false, length = 20)
    private FileType fileType;

    @NotNull
    @Column(name = "file_size", nullable = false)
    private Long fileSize;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "parsing_status", nullable = false, length = 20)
    @Builder.Default
    private ParsingStatus parsingStatus = ParsingStatus.NOT_STARTED;

    @Column(name = "latest_analysis_date")
    private LocalDateTime latestAnalysisDate;

    // =====================================================
    // Relationships
    // =====================================================

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonBackReference
    @JoinColumn(
            name = "user_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_resume_user")
    )
    private User user;

    @JsonManagedReference
    @OneToOne(
            mappedBy = "resume",
            fetch = FetchType.LAZY,
            cascade = CascadeType.REMOVE,
            orphanRemoval = true
    )
    private ResumeContent resumeContent;

    @Builder.Default
    @JsonManagedReference
    @OneToMany(
            mappedBy = "resume",
            fetch = FetchType.LAZY,
            cascade = CascadeType.REMOVE,
            orphanRemoval = true
    )
    private List<Analysis> analyses = new ArrayList<>();

    // =====================================================
    // Factory Method
    // =====================================================

    public static Resume create(
            String title,
            String originalFileName,
            String storedFileName,
            String filePath,
            FileType fileType,
            Long fileSize
    ) {
        return Resume.builder()
                .title(title)
                .originalFileName(originalFileName)
                .storedFileName(storedFileName)
                .filePath(filePath)
                .fileType(fileType)
                .fileSize(fileSize)
                .parsingStatus(ParsingStatus.NOT_STARTED)
                .build();
    }

    public void updateMetadata(
            String title,
            String originalFileName,
            String storedFileName,
            String filePath,
            FileType fileType,
            Long fileSize
    ) {
        this.title = title;
        this.originalFileName = originalFileName;
        this.storedFileName = storedFileName;
        this.filePath = filePath;
        this.fileType = fileType;
        this.fileSize = fileSize;
    }

    // =====================================================
    // Business Methods
    // =====================================================

    public void markParsingStarted() {
        this.parsingStatus = ParsingStatus.PROCESSING;
    }

    public void markParsingSuccess() {
        this.parsingStatus = ParsingStatus.SUCCESS;
    }

    public void markParsingFailed() {
        this.parsingStatus = ParsingStatus.FAILED;
    }

    public void updateLatestAnalysisDate(LocalDateTime latestAnalysisDate) {
        this.latestAnalysisDate = latestAnalysisDate;
    }

    // =====================================================
    // Relationship Helpers
    // =====================================================

    void assignUser(User user) {
        this.user = user;
    }

    void removeUser() {
        this.user = null;
    }

    public void assignResumeContent(ResumeContent resumeContent) {
        this.resumeContent = resumeContent;

        if (resumeContent != null) {
            resumeContent.assignResume(this);
        }
    }

    public void removeResumeContent() {

        if (this.resumeContent != null) {
            this.resumeContent.removeResume();
        }

        this.resumeContent = null;
    }

    public void addAnalysis(Analysis analysis) {

        if (analysis == null || analyses.contains(analysis)) {
            return;
        }

        analyses.add(analysis);
        analysis.assignResume(this);
    }

    public void removeAnalysis(Analysis analysis) {

        if (analysis == null) {
            return;
        }

        analyses.remove(analysis);
        analysis.removeResume();
    }

    public List<Analysis> getAnalyses() {
        return Collections.unmodifiableList(analyses);
    }
}