package com.nandini.aiagent;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

@RestController
public class ResumeUploadController {

    @PostMapping("/uploadResume")
    public String uploadResume(@RequestParam("file") MultipartFile file) {

        try {
            InputStream inputStream = file.getInputStream();

            PDDocument document = PDDocument.load(inputStream);

            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(document);

            document.close();

            return analyze(text.toLowerCase());

        } catch (Exception e) {
            return "Error reading PDF: " + e.getMessage();
        }
    }

    private String analyze(String text) {

        int score = 0;
        StringBuilder result = new StringBuilder();

        result.append("📄 PDF RESUME ANALYSIS\n\n");

        if (text.contains("java")) score += 2;
        if (text.contains("spring")) score += 2;
        if (text.contains("sql")) score += 2;
        if (text.contains("project")) score += 1;
        if (text.contains("github")) score += 1;
        if (text.contains("internship")) score += 1;
        if (text.contains("certification")) score += 1;

        result.append("⭐ SCORE: ").append(score).append("/10\n\n");

        if (score >= 8) {
            result.append("🔥 Excellent Resume");
        } else if (score >= 5) {
            result.append("👍 Good Resume");
        } else {
            result.append("⚠ Needs Improvement");
        }

        return result.toString();
    }
}