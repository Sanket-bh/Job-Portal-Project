package com.project.jobPortal.util;

import org.springframework.web.multipart.MultipartFile;

public class FileValidator {


    public static void validatePdf(MultipartFile file) {

        if (file == null || file.isEmpty()) {
            throw new RuntimeException("Resume file is required");
        }

        if (!"application/pdf".equals(file.getContentType())) {
            throw new RuntimeException("Only PDF files are allowed");
        }
    }

    public static void validateSize(MultipartFile file) {

        long maxSize = 2 * 1024 * 1024; // 2MB

        if (file.getSize() > maxSize) {
            throw new RuntimeException("File size must be less than 2MB");
        }
    }



}
