package com.rithik.airesumeanalyser.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.rithik.airesumeanalyser.Ai.dto.ResumeExtractionResult;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Entity
@Table(name = "resume_contents")
@Getter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ResumeContent extends BaseEntity {

    // =====================================================
    // Fields
    // =====================================================

    @Lob
    @Column(name = "raw_text", nullable = false, columnDefinition = "LONGTEXT")
    private String rawText;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    @Builder.Default
    private List<String> skills = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    @Builder.Default
    private List<String> education = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    @Builder.Default
    private List<String> experience = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    @Builder.Default
    private List<String> projects = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    @Builder.Default
    private List<String> certifications = new ArrayList<>();

    // =====================================================
    // Relationships
    // =====================================================

    @OneToOne(fetch = FetchType.LAZY)
    @JsonBackReference
    @JoinColumn(
            name = "resume_id",
            nullable = false,
            unique = true,
            foreignKey = @ForeignKey(name = "fk_resume_content_resume")
    )
    private Resume resume;

    // =====================================================
    // Factory Method
    // =====================================================

    public static ResumeContent create(
            String rawText,
            List<String> skills,
            List<String> education,
            List<String> experience,
            List<String> projects,
            List<String> certifications
    ) {
        return ResumeContent.builder()
                .rawText(rawText)
                .skills(skills != null ? new ArrayList<>(skills) : new ArrayList<>())
                .education(education != null ? new ArrayList<>(education) : new ArrayList<>())
                .experience(experience != null ? new ArrayList<>(experience) : new ArrayList<>())
                .projects(projects != null ? new ArrayList<>(projects) : new ArrayList<>())
                .certifications(certifications != null ? new ArrayList<>(certifications) : new ArrayList<>())
                .build();
    }

    // =====================================================
    // Business Methods
    // =====================================================

    public void updateParsedContent(
            String rawText,
            List<String> skills,
            List<String> education,
            List<String> experience,
            List<String> projects,
            List<String> certifications
    ) {
        this.rawText = rawText;
        this.skills = new ArrayList<>(skills);
        this.education = new ArrayList<>(education);
        this.experience = new ArrayList<>(experience);
        this.projects = new ArrayList<>(projects);
        this.certifications = new ArrayList<>(certifications);
    }

    public static ResumeContent fromExtractionResult(
            String rawText,
            ResumeExtractionResult result) {

        return create(
                rawText,
                result.getSkills(),
                result.getEducation(),
                result.getExperience(),
                result.getProjects(),
                result.getCertifications()
        );
    }

    // =====================================================
    // Relationship Helpers
    // =====================================================

    void assignResume(Resume resume) {
        this.resume = resume;
    }

    void removeResume() {
        this.resume = null;
    }

    // =====================================================
    // Read-only Collections
    // =====================================================

    public List<String> getSkills() {
        return Collections.unmodifiableList(skills);
    }

    public List<String> getEducation() {
        return Collections.unmodifiableList(education);
    }

    public List<String> getExperience() {
        return Collections.unmodifiableList(experience);
    }

    public List<String> getProjects() {
        return Collections.unmodifiableList(projects);
    }

    public List<String> getCertifications() {
        return Collections.unmodifiableList(certifications);
    }
}