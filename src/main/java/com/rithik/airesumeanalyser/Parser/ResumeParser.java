package com.rithik.airesumeanalyser.Parser;

import org.springframework.web.multipart.MultipartFile;

public interface ResumeParser {

    boolean supports(String fileName);

    String extractText(MultipartFile file);

}