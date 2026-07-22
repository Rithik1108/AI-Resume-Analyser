package com.rithik.airesumeanalyser;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class AiResumeAnalyserApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiResumeAnalyserApplication.class, args);
    }

}
