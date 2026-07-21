package com.rithik.airesumeanalyser.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "analyses")
@Getter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Analysis extends BaseEntity {

    // =====================================================
    // Fields
    // =====================================================

    @Column(name = "overall_score", nullable = false, precision = 5, scale = 2)
    private BigDecimal overallScore;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "matched_skills", columnDefinition = "json")
    @Builder.Default
    private List<String> matchedSkills = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "missing_skills", columnDefinition = "json")
    @Builder.Default
    private List<String> missingSkills = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    @Builder.Default
    private List<String> strengths = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    @Builder.Default
    private List<String> weaknesses = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    @Builder.Default
    private List<String> suggestions = new ArrayList<>();

    @Column(name = "ai_model", length = 100)
    private String aiModel;

    @Column(name = "prompt_version", length = 50)
    private String promptVersion;

    @Column(name = "analyzed_at", nullable = false)
    private LocalDateTime analyzedAt;

    // =====================================================
    // Relationships
    // =====================================================

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonBackReference
    @JoinColumn(
            name = "resume_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_analysis_resume")
    )
    private Resume resume;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "job_description_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_analysis_job_description")
    )
    private JobDescription jobDescription;

    // =====================================================
    // Factory Method
    // =====================================================

    public static Analysis create(
            BigDecimal overallScore,
            List<String> matchedSkills,
            List<String> missingSkills,
            List<String> strengths,
            List<String> weaknesses,
            List<String> suggestions,
            String aiModel,
            String promptVersion,
            LocalDateTime analyzedAt
    ) {

        return Analysis.builder()
                .overallScore(overallScore)
                .matchedSkills(matchedSkills != null
                        ? new ArrayList<>(matchedSkills)
                        : new ArrayList<>())
                .missingSkills(missingSkills != null
                        ? new ArrayList<>(missingSkills)
                        : new ArrayList<>())
                .strengths(
                        strengths != null
                                ? new ArrayList<>(strengths)
                                : new ArrayList<>()
                )
                .weaknesses(
                        weaknesses != null
                                ? new ArrayList<>(weaknesses)
                                : new ArrayList<>()
                )
                .suggestions(
                        suggestions != null
                                ? new ArrayList<>(suggestions)
                                : new ArrayList<>()
                )
                .aiModel(aiModel)
                .promptVersion(promptVersion)
                .analyzedAt(analyzedAt)
                .build();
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

    void assignJobDescription(JobDescription jobDescription) {
        this.jobDescription = jobDescription;
    }

    void removeJobDescription() {
        this.jobDescription = null;
    }
}
