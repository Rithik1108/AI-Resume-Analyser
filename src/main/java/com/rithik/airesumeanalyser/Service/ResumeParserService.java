package com.rithik.airesumeanalyser.Service;

import org.springframework.web.multipart.MultipartFile;

public interface ResumeParserService {

    String extractText(MultipartFile file);

}