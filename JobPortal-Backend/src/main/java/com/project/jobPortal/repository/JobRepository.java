package com.project.jobPortal.repository;



import com.project.jobPortal.entity.Job;
import com.project.jobPortal.enums.SpamStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {

    List<Job> findByRecruiterEmail(String recruiterEmail);
    List<Job> findByActiveTrue();

    List<Job> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
            String title,
            String description
    );

    List<Job> findBySpamStatus(SpamStatus spamStatus);
    List<Job> findBySpamStatusIn(List<SpamStatus> statuses);

}
