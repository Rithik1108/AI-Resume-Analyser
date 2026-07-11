package com.rithik.airesumeanalyser.Repository;

import com.rithik.airesumeanalyser.Entity.Analysis;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnalysisRepository extends JpaRepository<Analysis, Long> {

    List<Analysis> findByResumeId(Long resumeId);

    List<Analysis> findByJobDescriptionId(Long jobDescriptionId);

    List<Analysis> findByResumeIdAndJobDescriptionId(
            Long resumeId,
            Long jobDescriptionId
    );
}