package com.rithik.airesumeanalyser.Entity;

import com.rithik.airesumeanalyser.Entity.BaseEntity;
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
@Table(name = "job_descriptions")
@Getter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class JobDescription extends BaseEntity {

    // =====================================================
    // Fields
    // =====================================================

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false, length = 150)
    private String company;

    @Column(length = 100)
    private String location;

    @Column(name = "experience_level", length = 50)
    private String experienceLevel;

    @Lob
    @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String description;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "required_skills", columnDefinition = "json")
    @Builder.Default
    private List<String> requiredSkills = new ArrayList<>();

    @Column(name = "salary_range", length = 100)
    private String salaryRange;

    // =====================================================
    // Relationships
    // =====================================================

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "user_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_job_description_user")
    )
    private User user;

    @OneToOne(
            mappedBy = "jobDescription",
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private JobDescriptionContent jobDescriptionContent;

    @Builder.Default
    @OneToMany(
            mappedBy = "jobDescription",
            fetch = FetchType.LAZY,
            cascade = CascadeType.REMOVE,
            orphanRemoval = true
    )
    private List<Analysis> analyses = new ArrayList<>();

    // =====================================================
    // Factory Method
    // =====================================================

    public static JobDescription create(
            String title,
            String company,
            String location,
            String experienceLevel,
            String description,
            List<String> requiredSkills,
            String salaryRange
    ) {

        return JobDescription.builder()
                .title(title)
                .company(company)
                .location(location)
                .experienceLevel(experienceLevel)
                .description(description)
                .requiredSkills(
                        requiredSkills != null
                                ? new ArrayList<>(requiredSkills)
                                : new ArrayList<>()
                )
                .salaryRange(salaryRange)
                .build();
    }

    // =====================================================
    // Relationship Helpers
    // =====================================================

    public void assignJobDescriptionContent(JobDescriptionContent content) {

        if (content == null) {
            return;
        }

        this.jobDescriptionContent = content;
        content.assignJobDescription(this);
    }

    public void removeJobDescriptionContent() {

        if (jobDescriptionContent == null) {
            return;
        }

        jobDescriptionContent.removeJobDescription();
        jobDescriptionContent = null;
    }

    void assignUser(User user) {
        this.user = user;
    }

    void removeUser() {
        this.user = null;
    }

    public void addAnalysis(Analysis analysis) {

        if (analysis == null || analyses.contains(analysis)) {
            return;
        }

        analyses.add(analysis);
        analysis.assignJobDescription(this);
    }

    public void removeAnalysis(Analysis analysis) {

        if (analysis == null) {
            return;
        }

        analyses.remove(analysis);
        analysis.removeJobDescription();
    }

    // =====================================================
    // Read Only Collections
    // =====================================================

    public List<Analysis> getAnalyses() {
        return Collections.unmodifiableList(analyses);
    }
}