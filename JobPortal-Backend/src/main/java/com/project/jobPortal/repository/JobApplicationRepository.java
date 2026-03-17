package com.project.jobPortal.repository;


import com.project.jobPortal.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface JobApplicationRepository
        extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByJobId(Long jobId);

    List<JobApplication> findByApplicantEmail(String applicantEmail);

    boolean existsByJobIdAndApplicantEmail(Long jobId, String applicantEmail);

    long countByApplicantEmailAndAppliedAtBetween(
            String email,
            LocalDateTime start,
            LocalDateTime end
    );

    List<JobApplication> findByJobIdOrderByMatchScoreDesc(Long jobId);

}
