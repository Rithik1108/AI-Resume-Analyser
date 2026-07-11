package com.rithik.airesumeanalyser.Repository;

import com.rithik.airesumeanalyser.Entity.ResumeContent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ResumeContentRepository extends JpaRepository<ResumeContent, Long> {

    Optional<ResumeContent> findByResumeId(Long resumeId);
}