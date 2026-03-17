package com.project.jobPortal.repository;

import com.project.jobPortal.entity.JobReport;
import com.project.jobPortal.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobReportRepository extends JpaRepository<JobReport, Long> {

    long countByJob(Job job);

    boolean existsByJobAndUserEmail(Job job, String userEmail);
}
