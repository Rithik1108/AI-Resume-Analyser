package com.rithik.airesumeanalyser.Service.impl;

import com.rithik.airesumeanalyser.Exception.InvalidFileException;
import com.rithik.airesumeanalyser.Parser.ResumeParser;
import com.rithik.airesumeanalyser.Service.ResumeParserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResumeParserServiceImpl implements ResumeParserService {

    private final List<ResumeParser> resumeParsers;

    @Override
    public String extractText(MultipartFile file) {

        String fileName = file.getOriginalFilename();

        if (fileName == null || fileName.isBlank()) {
            throw new InvalidFileException("Invalid file name.");
        }

        ResumeParser parser = resumeParsers.stream()
                .filter(p -> p.supports(fileName))
                .findFirst()
                .orElseThrow(() ->
                        new InvalidFileException(
                                "Unsupported resume format."
                        )
                );

        return parser.extractText(file);
    }
}