package com.project.jobPortal.service;

import com.project.jobPortal.dto.admin.JobReviewResponse;
import com.project.jobPortal.entity.Job;
import com.project.jobPortal.entity.Role;
import com.project.jobPortal.entity.User;
import com.project.jobPortal.enums.SpamStatus;
import com.project.jobPortal.enums.UserRole;
import com.project.jobPortal.repository.JobRepository;
import com.project.jobPortal.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AdminService {

    private final JobRepository jobRepository;
    private final UserRepository userRepository;

    public AdminService(JobRepository jobRepository,
                        UserRepository userRepository) {
        this.jobRepository = jobRepository;
        this.userRepository = userRepository;
    }

    //  Approve recruiter
    public void approveRecruiter(Long recruiterId) {
        User recruiter = userRepository.findById(recruiterId)
                .orElseThrow(() -> new RuntimeException("Recruiter not found"));
        recruiter.setActive(true);
        userRepository.save(recruiter);
    }

    //  Block recruiter
    public void blockRecruiter(Long recruiterId) {
        User recruiter = userRepository.findById(recruiterId)
                .orElseThrow(() -> new RuntimeException("Recruiter not found"));
        recruiter.setActive(false);
        userRepository.save(recruiter);
    }

    //  View flagged spam jobs
    public List<JobReviewResponse> getFlaggedJobs() {

        return jobRepository
                .findBySpamStatusIn(
                        List.of(
                                SpamStatus.SPAM,
                                SpamStatus.SUSPECT,
                                SpamStatus.FLAGGED
                        )
                )
                .stream()
                .map(job -> new JobReviewResponse(
                        job.getId(),
                        job.getTitle(),
                        job.getCompanyName(),
                        job.getSpamStatus()
                ))
                .collect(Collectors.toList());
    }

    public void flagJob(Long jobId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        job.setSpamStatus(SpamStatus.FLAGGED);
        jobRepository.save(job);
    }

    public List<User> getAllRecruiters() {
        return userRepository.findByRole(UserRole.RECRUITER);
    }



    //  Delete job
    public void deleteJob(Long jobId) {
        if (!jobRepository.existsById(jobId)) {
            throw new RuntimeException("Job not found");
        }
        jobRepository.deleteById(jobId);
    }



    public Map<String, Long> platformStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("users", userRepository.count());
        stats.put("jobs", jobRepository.count());
        stats.put("applications", jobRepository.count());
        return stats;
    }

}
