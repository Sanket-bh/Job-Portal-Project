package com.project.jobPortal.dto.job;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JobSearchRequest {

    private String keyword;
    private String location;
}
