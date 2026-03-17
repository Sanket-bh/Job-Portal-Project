package com.project.jobPortal.entity;



import com.project.jobPortal.enums.JobStatus;
import com.project.jobPortal.enums.SpamStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "jobs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 2000)
    private String description;

    private String location;


    private String recruiterEmail;

    @Enumerated(EnumType.STRING)
    private JobStatus status;

    private boolean active;

    @Enumerated(EnumType.STRING)
    private SpamStatus spamStatus;



    private LocalDateTime expiryDate;

    public String getRequiredSkills() {
        return this.description; // or description if that's what you used
    }

    private String companyName;



}
