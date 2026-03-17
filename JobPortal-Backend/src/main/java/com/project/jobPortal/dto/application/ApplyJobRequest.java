package com.project.jobPortal.dto.application;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApplyJobRequest {

    private Long jobId;
    private String applicantEmail;
    private String resumeText;



}
