package com.project.jobPortal.controller;

import com.project.jobPortal.dto.application.ApplicationResponse;
import com.project.jobPortal.dto.application.ApplyJobRequest;
import com.project.jobPortal.enums.ApplicationStatus;
import com.project.jobPortal.service.ApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApplicationController {

    private final ApplicationService service;

    public ApplicationController(ApplicationService service) {
        this.service = service;
    }


//    Recruiter: view applications for a specific job
//    GET /api/recruiter/applications/job/{jobId}

    @GetMapping("/recruiter/applications/job/{jobId}")
    public ResponseEntity<List<ApplicationResponse>> getApplicationsForJob(
            @PathVariable Long jobId) {

        return ResponseEntity.ok(
                service.getApplicationsForJob(jobId)
        );
    }


//    Recruiter: update application status
//    PUT /api/recruiter/applications/{applicationId}/status?status=APPROVED

    @PutMapping("/recruiter/applications/{applicationId}/status")
    public ResponseEntity<String> updateStatus(
            @PathVariable Long applicationId,
            @RequestParam ApplicationStatus status) {

        service.updateApplicationStatus(applicationId, status);
        return ResponseEntity.ok("Application status updated");
    }


    @PostMapping("/applications/apply")

    public ResponseEntity<String> applyJob(
            @RequestBody ApplyJobRequest request,
            Authentication authentication) {

        String email = authentication.getName();

        service.applyJob(request.getJobId(), email);

        return ResponseEntity.ok("Applied successfully");
    }

    @GetMapping("/applications")
    public ResponseEntity<List<ApplicationResponse>> getMyApplications(
            org.springframework.security.core.Authentication authentication) {

        String email = authentication.getName(); // 🔐 from JWT

        return ResponseEntity.ok(
                service.getMyApplications(email)
        );
    }

}
