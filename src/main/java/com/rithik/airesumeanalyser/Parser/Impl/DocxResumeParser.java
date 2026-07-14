package com.rithik.airesumeanalyser.Parser.Impl;

import com.rithik.airesumeanalyser.Exception.InvalidFileException;
import com.rithik.airesumeanalyser.Parser.ResumeParser;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Component
public class DocxResumeParser implements ResumeParser {

    @Override
    public boolean supports(String fileName) {
        return fileName != null &&
                fileName.toLowerCase().endsWith(".docx");
    }

    @Override
    public String extractText(MultipartFile file) {

        try (
                XWPFDocument document = new XWPFDocument(file.getInputStream())
        ) {

            return document.getParagraphs()
                    .stream()
                    .map(paragraph -> paragraph.getText())
                    .filter(text -> !text.isBlank())
                    .reduce((a, b) -> a + System.lineSeparator() + b)
                    .orElse("");

        } catch (IOException e) {
            throw new InvalidFileException("Unable to parse DOCX file.");
        }
    }
}