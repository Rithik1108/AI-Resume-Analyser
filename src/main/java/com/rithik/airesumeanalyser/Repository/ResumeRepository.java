package com.rithik.airesumeanalyser.Repository;

import com.rithik.airesumeanalyser.Entity.Resume;
import com.rithik.airesumeanalyser.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ResumeRepository extends JpaRepository<Resume, Long> {

    List<Resume> findByUser(User user);

    Optional<Resume> findByIdAndUser(Long id, User user);
}