package com.project.jobPortal.service;


import com.project.jobPortal.dto.job.JobCreateRequest;
import com.project.jobPortal.dto.job.JobResponse;
import com.project.jobPortal.dto.job.JobSearchRequest;
import com.project.jobPortal.entity.Job;
import com.project.jobPortal.entity.JobReport;
import com.project.jobPortal.enums.JobStatus;
import com.project.jobPortal.enums.SpamStatus;
import com.project.jobPortal.repository.JobApplicationRepository;
import com.project.jobPortal.repository.JobReportRepository;
import com.project.jobPortal.repository.JobRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class JobService {

    private final JobRepository repository;
    private final SpamDetectionService spamDetectionService;
    private final JobReportRepository jobReportRepository;
    private final JobApplicationRepository applicationRepository;


    public JobResponse createJob(JobCreateRequest request) {

        //  Detect spam
        SpamStatus spamStatus = spamDetectionService.analyzeJobPost(
                request.getTitle(),
                request.getDescription()
        );

// Build job
        Job job = Job.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .location(request.getLocation())
                .companyName(request.getCompany())
                .recruiterEmail(request.getRecruiterEmail())
                .status(JobStatus.OPEN)
                .active(true)
                .spamStatus(spamStatus)
                .build();



        repository.save(job);
        return map(job);
    }

    public List<JobResponse> getRecruiterJobs(String recruiterEmailFromToken) {
        return repository.findByRecruiterEmail(recruiterEmailFromToken)
                .stream()
                .map(this::map)
                .collect(Collectors.toList());
    }


    private JobResponse map(Job job) {
        return JobResponse.builder()
                .id(job.getId())
                .title(job.getTitle())
                .company(job.getCompanyName())
                .location(job.getLocation())
                .description(job.getDescription())
                .build();
    }


    // View all active jobs
    public List<JobResponse> getAllActiveJobs(String applicantEmail) {

        List<Long> appliedJobIds = applicationRepository
                .findByApplicantEmail(applicantEmail)
                .stream()
                .map(app -> app.getJobId())
                .collect(Collectors.toList());

        return repository.findByActiveTrue()
                .stream()
                .filter(Job::isActive)
                .filter(job -> job.getSpamStatus() != SpamStatus.FLAGGED)
                .filter(job -> !appliedJobIds.contains(job.getId())) // ✅ hide applied jobs
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }


    public void reportJob(Long jobId, String userEmail) {

        Job job = repository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        // prevent duplicate report
        if (jobReportRepository.existsByJobAndUserEmail(job, userEmail)) {
            throw new RuntimeException("You already reported this job");
        }

        JobReport report = JobReport.builder()
                .job(job)
                .userEmail(userEmail)
                .build();

        jobReportRepository.save(report);

        long reportCount = jobReportRepository.countByJob(job);

        // auto flag if 2 reports
        if (reportCount >= 2) {
            job.setSpamStatus(SpamStatus.FLAGGED);
            repository.save(job);
        }
    }


    // Search jobs
    public List<JobResponse> searchJobs(JobSearchRequest request) {
        return repository
                .findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
                        request.getKeyword(),
                        request.getKeyword()
                )
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private JobResponse mapToResponse(Job job) {
        return JobResponse.builder()
                .id(job.getId())
                .title(job.getTitle())
                .company(job.getCompanyName())
                .location(job.getLocation())
                .description(job.getDescription())
                .build();
    }

//    @Scheduled(cron = "0 0 0 * * ?")
//    public void closeExpiredJobs() {
//        repository.findAll().stream()
//                .filter(job -> job.getExpiryDate() != null &&
//                        job.getExpiryDate().isBefore(LocalDateTime.now()))
//                .forEach(job -> {
//                    job.setStatus(JobStatus.CLOSED);
//                    repository.save(job);
//                });
//
//
//    }

}
