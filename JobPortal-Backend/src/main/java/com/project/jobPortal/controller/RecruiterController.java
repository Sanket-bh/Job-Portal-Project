package com.project.jobPortal.controller;

import com.project.jobPortal.entity.User;
import com.project.jobPortal.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RecruiterController {

    private final UserRepository userRepository;

    @GetMapping("/recruiter/resume/{email}")
    public ResponseEntity<Resource> previewApplicantResume(
            @PathVariable String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getResumePath() == null) {
            throw new RuntimeException("Resume not uploaded");
        }

        String uploadDir = System.getProperty("user.dir") + "/uploads/resumes/";
        Path path = Paths.get(uploadDir + user.getResumePath());

        Resource resource = new FileSystemResource(path);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .body(resource);
    }
}

