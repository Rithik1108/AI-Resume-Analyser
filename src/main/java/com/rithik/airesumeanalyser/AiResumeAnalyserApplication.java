package com.rithik.airesumeanalyser;

import com.rithik.airesumeanalyser.Ai.config.GeminiProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@EnableConfigurationProperties(GeminiProperties.class)
@SpringBootApplication
public class AiResumeAnalyserApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiResumeAnalyserApplication.class, args);
    }

}
