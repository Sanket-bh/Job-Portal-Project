package com.project.jobPortal.controller;

import com.project.jobPortal.dto.admin.JobReviewResponse;
import com.project.jobPortal.entity.User;
import com.project.jobPortal.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    //  Approve recruiter
    @PutMapping("/recruiter/{id}/approve")
    public String approveRecruiter(@PathVariable Long id) {
        adminService.approveRecruiter(id);
        return "Recruiter approved";
    }

    //  Block recruiter
    @PutMapping("/recruiter/{id}/block")
    public String blockRecruiter(@PathVariable Long id) {
        adminService.blockRecruiter(id);
        return "Recruiter blocked";
    }
//
//    //  View flagged jobs
    @GetMapping("/jobs/flagged")
    public List<JobReviewResponse> getFlaggedJobs() {
        return adminService.getFlaggedJobs();
    }

    @PutMapping("/jobs/{id}/flag")
    public String flagJob(@PathVariable Long id) {
        adminService.flagJob(id);
        return "Job flagged";
    }


    // 🗑 Delete job
    @DeleteMapping("/jobs/{id}")
    public String deleteJob(@PathVariable Long id) {
        adminService.deleteJob(id);
        return "Job deleted";
    }

    @GetMapping("/recruiters")
    public ResponseEntity<List<User>> getAllRecruiters() {
        return ResponseEntity.ok(adminService.getAllRecruiters());
    }




    @GetMapping("/stats")
    public ResponseEntity<?> stats() {
        return ResponseEntity.ok(adminService.platformStats());
    }

}
