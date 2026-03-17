package com.project.jobPortal.service;

import com.project.jobPortal.dto.application.ApplicationResponse;
import com.project.jobPortal.entity.Job;
import com.project.jobPortal.entity.JobApplication;
import com.project.jobPortal.entity.User;
import com.project.jobPortal.enums.ApplicationStatus;
import com.project.jobPortal.repository.JobApplicationRepository;
import com.project.jobPortal.repository.JobRepository;
import com.project.jobPortal.repository.UserRepository;
import com.project.jobPortal.util.MatchScoreCalculator;
import com.project.jobPortal.util.ResumeParser;
import org.springframework.stereotype.Service;

import java.io.File;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApplicationService {

    private final JobApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final MatchScoreCalculator matchScoreCalculator;
    private final NotificationService notificationService;
    private final UserRepository userRepository;

    public ApplicationService(JobApplicationRepository applicationRepository,
                              JobRepository jobRepository,
                              MatchScoreCalculator matchScoreCalculator,
                              NotificationService notificationService,
                              UserRepository userRepository) {
        this.applicationRepository = applicationRepository;
        this.jobRepository = jobRepository;
        this.matchScoreCalculator = matchScoreCalculator;
        this.notificationService = notificationService;
        this.userRepository = userRepository;
    }

    // ================= APPLY FOR JOB =================
    public void applyJob(Long jobId, String applicantEmail) {

        // 1️⃣ Prevent duplicate applications
        boolean alreadyApplied =
                applicationRepository.existsByJobIdAndApplicantEmail(
                        jobId,
                        applicantEmail
                );

        if (alreadyApplied) {
            throw new RuntimeException("You have already applied for this job");
        }

        // 2️⃣ Rate limit: max 5 applications per day
        LocalDateTime startOfDay = LocalDateTime.now()
                .toLocalDate()
                .atStartOfDay();

        LocalDateTime endOfDay = startOfDay.plusDays(1);

        long todayApplications =
                applicationRepository.countByApplicantEmailAndAppliedAtBetween(
                        applicantEmail,
                        startOfDay,
                        endOfDay
                );

        if (todayApplications >= 5) {
            throw new RuntimeException("Daily job application limit reached (5/day)");
        }

        // 3️⃣ Fetch job
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        // 4️⃣ Fetch user
        User user = userRepository.findByEmail(applicantEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getResumePath() == null) {
            throw new RuntimeException("Please upload resume before applying");
        }

        // 5️⃣ Load resume file
        String uploadDir = System.getProperty("user.dir") + "/uploads/resumes/";
        File resumeFile = new File(uploadDir + user.getResumePath());

        if (!resumeFile.exists()) {
            throw new RuntimeException("Resume file not found");
        }

        // 6️⃣ Extract resume text from PDF
        String resumeText = ResumeParser.extractTextFromFile(resumeFile);

        // 7️⃣ Calculate match score & skill gap
        int matchScore = matchScoreCalculator.calculateMatchScore(
                resumeText,
                job.getRequiredSkills()
        );

        String skillGap = matchScoreCalculator.findMissingSkills(
                resumeText,
                job.getRequiredSkills()
        );

        // 8️⃣ Save application
        JobApplication application = JobApplication.builder()
                .jobId(job.getId())
                .applicantEmail(applicantEmail)
                .status(ApplicationStatus.APPLIED)
                .matchScore(matchScore)
                .skillGap(skillGap)
                .appliedAt(LocalDateTime.now())
                .build();

        applicationRepository.save(application);

        // 9️⃣ Notify applicant
        notificationService.notify(
                applicantEmail,
                "Your application was submitted successfully"
        );
    }

    // ================= VIEW APPLICATIONS FOR JOB (RECRUITER) =================
    public List<ApplicationResponse> getApplicationsForJob(Long jobId) {

        return applicationRepository
                .findByJobIdOrderByMatchScoreDesc(jobId)
                .stream()
                .map(app -> {

                    User user = userRepository
                            .findByEmail(app.getApplicantEmail())
                            .orElse(null);

                    boolean hasResume =
                            user != null && user.getResumePath() != null;

                    return ApplicationResponse.builder()
                            .applicationId(app.getId())
                            .jobId(app.getJobId())
                            .applicantEmail(app.getApplicantEmail())
                            .status(app.getStatus())
                            .matchScore(app.getMatchScore())
                            .skillGap(app.getSkillGap())
                            .appliedAt(app.getAppliedAt())
                            .resumeUploaded(hasResume)   // ✅ added
                            .build();
                })
                .collect(Collectors.toList());
    }


    // ================= UPDATE APPLICATION STATUS =================
    public void updateApplicationStatus(Long applicationId,
                                        ApplicationStatus status) {

        JobApplication application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        application.setStatus(status);
        applicationRepository.save(application);

        notificationService.notify(
                application.getApplicantEmail(),
                "Your application status changed to " + status
        );
    }

    // ================= VIEW MY APPLICATIONS (JOB SEEKER) =================
    public List<ApplicationResponse> getMyApplications(String applicantEmail) {

        return applicationRepository.findByApplicantEmail(applicantEmail)
                .stream()
                .map(app -> {

                    Job job = jobRepository.findById(app.getJobId())
                            .orElse(null);

                    return ApplicationResponse.builder()
                            .applicationId(app.getId())
                            .jobId(app.getJobId())
                            .jobTitle(job != null ? job.getTitle() : null)
                            .companyName(job != null ? job.getCompanyName() : null)
                            .location(job != null ? job.getLocation() : null)
                            .status(app.getStatus())
                            .matchScore(app.getMatchScore())
                            .skillGap(app.getSkillGap())
                            .appliedAt(app.getAppliedAt())
                            .build();
                })
                .collect(Collectors.toList());
    }

}
