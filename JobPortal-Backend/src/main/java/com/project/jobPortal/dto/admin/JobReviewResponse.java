package com.project.jobPortal.dto.admin;

import com.project.jobPortal.enums.SpamStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class JobReviewResponse {

    private Long jobId;
    private String jobTitle;
    private String companyName;
    private SpamStatus spamStatus;
}
