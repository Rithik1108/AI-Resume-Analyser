package com.rithik.airesumeanalyser.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.rithik.airesumeanalyser.Ai.dto.JobDescriptionExtractionResult;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Entity
@Table(name = "job_description_contents")
@Getter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class JobDescriptionContent extends BaseEntity {

    // =====================================================
    // Raw Text
    // =====================================================

    @Lob
    @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String rawText;

    // =====================================================
    // AI Extracted Information
    // =====================================================

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "required_skills", columnDefinition = "json")
    @Builder.Default
    private List<String> requiredSkills = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "preferred_skills", columnDefinition = "json")
    @Builder.Default
    private List<String> preferredSkills = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "education_requirements", columnDefinition = "json")
    @Builder.Default
    private List<String> educationRequirements = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "experience_requirements", columnDefinition = "json")
    @Builder.Default
    private List<String> experienceRequirements = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "responsibilities", columnDefinition = "json")
    @Builder.Default
    private List<String> responsibilities = new ArrayList<>();

    // =====================================================
    // Relationship
    // =====================================================

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "job_description_id",
            nullable = false,
            unique = true,
            foreignKey = @ForeignKey(name = "fk_job_description_content")
    )
    private JobDescription jobDescription;

    // =====================================================
    // Factory Method
    // =====================================================

    public static JobDescriptionContent create(
            String rawText,
            List<String> requiredSkills,
            List<String> preferredSkills,
            List<String> educationRequirements,
            List<String> experienceRequirements,
            List<String> responsibilities
    ) {

        return JobDescriptionContent.builder()
                .rawText(rawText)
                .requiredSkills(requiredSkills != null
                        ? new ArrayList<>(requiredSkills)
                        : new ArrayList<>())
                .preferredSkills(preferredSkills != null
                        ? new ArrayList<>(preferredSkills)
                        : new ArrayList<>())
                .educationRequirements(educationRequirements != null
                        ? new ArrayList<>(educationRequirements)
                        : new ArrayList<>())
                .experienceRequirements(experienceRequirements != null
                        ? new ArrayList<>(experienceRequirements)
                        : new ArrayList<>())
                .responsibilities(responsibilities != null
                        ? new ArrayList<>(responsibilities)
                        : new ArrayList<>())
                .build();
    }

    public static JobDescriptionContent fromExtractionResult(
            String rawText,
            JobDescriptionExtractionResult extractionResult
    ) {

        return JobDescriptionContent.builder()
                .rawText(rawText)
                .requiredSkills(
                        extractionResult.getRequiredSkills() != null
                                ? new ArrayList<>(extractionResult.getRequiredSkills())
                                : new ArrayList<>()
                )
                .preferredSkills(
                        extractionResult.getPreferredSkills() != null
                                ? new ArrayList<>(extractionResult.getPreferredSkills())
                                : new ArrayList<>()
                )
                .educationRequirements(
                        extractionResult.getEducationRequirements() != null
                                ? new ArrayList<>(extractionResult.getEducationRequirements())
                                : new ArrayList<>()
                )
                .experienceRequirements(
                        extractionResult.getExperienceRequirements() != null
                                ? new ArrayList<>(extractionResult.getExperienceRequirements())
                                : new ArrayList<>()
                )
                .responsibilities(
                        extractionResult.getResponsibilities() != null
                                ? new ArrayList<>(extractionResult.getResponsibilities())
                                : new ArrayList<>()
                )
                .build();
    }

    // =====================================================
    // Relationship Helpers
    // =====================================================

    void assignJobDescription(JobDescription jobDescription) {
        this.jobDescription = jobDescription;
    }

    void removeJobDescription() {
        this.jobDescription = null;
    }

    // =====================================================
    // Read Only Collections
    // =====================================================

    public List<String> getRequiredSkills() {
        return Collections.unmodifiableList(requiredSkills);
    }

    public List<String> getPreferredSkills() {
        return Collections.unmodifiableList(preferredSkills);
    }

    public List<String> getEducationRequirements() {
        return Collections.unmodifiableList(educationRequirements);
    }

    public List<String> getExperienceRequirements() {
        return Collections.unmodifiableList(experienceRequirements);
    }

    public List<String> getResponsibilities() {
        return Collections.unmodifiableList(responsibilities);
    }
}