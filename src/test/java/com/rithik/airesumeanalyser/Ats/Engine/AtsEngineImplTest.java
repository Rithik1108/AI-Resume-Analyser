package com.rithik.airesumeanalyser.Ats.Engine;

import com.rithik.airesumeanalyser.Ats.AtsAnalysisResult;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AtsEngineImplTest {

    @Autowired
    private AtsEngine atsEngine;

    @Test
    void shouldAnalyzeSkillsCorrectly() {

        List<String> resumeSkills = List.of(
                "Java",
                "Spring Boot",
                "SQL",
                "Git"
        );

        List<String> jobSkills = List.of(
                "Java",
                "Spring Boot",
                "Docker",
                "AWS"
        );

        AtsAnalysisResult result =
                atsEngine.analyze(resumeSkills, jobSkills);

        assertEquals(50, result.getOverallScore());

        assertTrue(result.getMatchedSkills().containsAll(
                List.of("java", "spring boot")));
        assertEquals(2, result.getMatchedSkills().size());

        assertTrue(result.getMissingSkills().containsAll(
                List.of("docker", "aws")));
        assertEquals(2, result.getMissingSkills().size());

        assertTrue(result.getExtraSkills().containsAll(
                List.of("sql", "git")));
        assertEquals(2, result.getExtraSkills().size());
    }
}
