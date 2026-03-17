package com.project.jobPortal.dto.job;



import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobResponse {

    private Long id;
    private String title;
    private String company;
    private String location;
    private String description;
}
