package com.project.jobPortal.dto.job;



import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JobCreateRequest {

    private String title;
    private String description;
    private String location;
    private String company;
    private String recruiterEmail;
}
