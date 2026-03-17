package com.project.jobPortal.util;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Component
public class ResumeParser {
    public static String saveResume(MultipartFile file) {

        try {
            String uploadDir = System.getProperty("user.dir") + "/uploads/resumes/";

            File directory = new File(uploadDir);

            //  Create folder if it does not exist
            if (!directory.exists()) {
                directory.mkdirs();
            }

            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

            File destination = new File(uploadDir + fileName);

            file.transferTo(destination);

            return fileName;

        } catch (IOException e) {
            throw new RuntimeException("Failed to store resume", e);
        }
    }

    public static void deleteResume(String fileName) {

        if (fileName == null || fileName.isEmpty()) {
            throw new RuntimeException("No resume found");
        }

        String uploadDir = System.getProperty("user.dir") + "/uploads/resumes/";
        File file = new File(uploadDir + fileName);

        if (file.exists()) {
            if (!file.delete()) {
                throw new RuntimeException("Failed to delete resume");
            }
        }
    }



    public static String extractTextFromFile(File file) {
        try (PDDocument document = PDDocument.load(file)) {
            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(document);
        } catch (IOException e) {
            throw new RuntimeException("Failed to extract resume text");
        }
    }






}
