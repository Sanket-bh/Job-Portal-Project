package com.project.jobPortal.controller;

import com.project.jobPortal.dto.job.JobCreateRequest;
import com.project.jobPortal.dto.job.JobResponse;
import com.project.jobPortal.dto.job.JobSearchRequest;
import com.project.jobPortal.service.JobService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }


//    Recruiter creates a job
//    POST /api/recruiter/jobs

    @PostMapping("/recruiter/jobs")
    public ResponseEntity<JobResponse> createJob(
            @RequestBody JobCreateRequest request) {

        return ResponseEntity.ok(jobService.createJob(request));
    }


//    Recruiter views THEIR jobs
//    GET /api/recruiter/jobs?recruiterEmail=x@y.com

    @GetMapping("/recruiter/jobs")
    public ResponseEntity<List<JobResponse>> getRecruiterJobs(
            org.springframework.security.core.Authentication authentication) {

        String email = authentication.getName(); // 🔥 From JWT

        return ResponseEntity.ok(
                jobService.getRecruiterJobs(email)
        );
    }



//    Public / Job Seeker: view all active jobs
//    GET /api/jobs

    @GetMapping("/jobs")
    public ResponseEntity<List<JobResponse>> getAllJobs(Authentication authentication) {

        if (authentication == null) {
            return ResponseEntity.ok(jobService.getAllActiveJobs(null));
        }

        String email = authentication.getName();
        return ResponseEntity.ok(jobService.getAllActiveJobs(email));
    }



//    Public job search
//    POST /api/jobs/search

    @PostMapping("/jobs/search")
    public ResponseEntity<List<JobResponse>> searchJobs(
            @RequestBody JobSearchRequest request) {

        return ResponseEntity.ok(jobService.searchJobs(request));
    }

    @PutMapping("/applications/report/{jobId}")
    public ResponseEntity<String> reportJob(
            @PathVariable Long jobId) {

        String userEmail =
                org.springframework.security.core.context.SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        jobService.reportJob(jobId, userEmail);

        return ResponseEntity.ok("Job reported");
    }


}
