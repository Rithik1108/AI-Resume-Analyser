package com.rithik.airesumeanalyser.Repository;

import com.rithik.airesumeanalyser.Entity.JobDescriptionContent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobDescriptionContentRepository
        extends JpaRepository<JobDescriptionContent, Long> {
}