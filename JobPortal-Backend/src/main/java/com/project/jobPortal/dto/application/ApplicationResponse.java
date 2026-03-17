package com.project.jobPortal.dto.application;



import com.project.jobPortal.enums.ApplicationStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationResponse {

    private Long applicationId;
    private Long jobId;
    private String applicantEmail;
    private LocalDateTime appliedAt;

    private ApplicationStatus status;
    private Integer matchScore;
    private String skillGap;

    private boolean resumeUploaded;
    private String jobTitle;
    private String companyName;
    private String location;


}
