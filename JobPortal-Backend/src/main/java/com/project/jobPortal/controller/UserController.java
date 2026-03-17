package com.project.jobPortal.controller;

import com.project.jobPortal.entity.User;
import com.project.jobPortal.repository.UserRepository;
import com.project.jobPortal.service.NotificationService;
import com.project.jobPortal.util.FileValidator;
import com.project.jobPortal.util.ResumeParser;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {
    private final NotificationService notificationService;
    private final UserRepository userRepository;
    private final ResumeParser resumeParser;

    @GetMapping("/notifications/{userId}")
    public Object getNotifications(@PathVariable String email) {
        return notificationService.getUserNotifications(email);
    }

    @PostMapping("/upload-resume")
    public ResponseEntity<String> uploadResume(
            @RequestParam MultipartFile resume,
            Authentication authentication) {

        FileValidator.validatePdf(resume);
        FileValidator.validateSize(resume);   // 🔥 new validation

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getResumePath() != null) {
            throw new RuntimeException("Resume already uploaded. Delete first.");
        }

        String fileName = ResumeParser.saveResume(resume);

        user.setResumePath(fileName);
        userRepository.save(user);

        return ResponseEntity.ok("Resume uploaded successfully");
    }




    @DeleteMapping("/delete-resume")
    public ResponseEntity<String> deleteResume(Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        ResumeParser.deleteResume(user.getResumePath());

        user.setResumePath(null);
        userRepository.save(user);

        return ResponseEntity.ok("Resume deleted successfully");
    }

    @GetMapping("/resume")
    public ResponseEntity<String> getResume(Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getResumePath() == null) {
            return ResponseEntity.ok("");
        }

        return ResponseEntity.ok(user.getResumePath());
    }

    @GetMapping("/resume/download")
    public ResponseEntity<Resource> downloadResume(Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getResumePath() == null) {
            throw new RuntimeException("No resume uploaded");
        }

        String uploadDir = System.getProperty("user.dir") + "/uploads/resumes/";
        Path path = Paths.get(uploadDir + user.getResumePath());

        Resource resource = new FileSystemResource(path);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + user.getResumePath() + "\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(resource);
    }

    @GetMapping("/resume/preview")
    public ResponseEntity<Resource> previewResume(Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getResumePath() == null) {
            throw new RuntimeException("No resume uploaded");
        }

        String uploadDir = System.getProperty("user.dir") + "/uploads/resumes/";
        Path path = Paths.get(uploadDir + user.getResumePath());

        Resource resource = new FileSystemResource(path);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .body(resource);
    }

}
