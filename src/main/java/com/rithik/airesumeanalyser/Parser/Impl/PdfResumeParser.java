package com.rithik.airesumeanalyser.Parser.Impl;

import com.rithik.airesumeanalyser.Exception.InvalidFileException;
import com.rithik.airesumeanalyser.Parser.ResumeParser;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Component
public class PdfResumeParser implements ResumeParser {

    @Override
    public boolean supports(String fileName) {
        return fileName != null &&
                fileName.toLowerCase().endsWith(".pdf");
    }

    @Override
    public String extractText(MultipartFile file) {

        try (PDDocument document = Loader.loadPDF(file.getBytes())) {

            PDFTextStripper stripper = new PDFTextStripper();

            return stripper.getText(document).trim();

        } catch (IOException e) {

            throw new InvalidFileException(
                    "Unable to parse PDF file."
            );
        }
    }
}