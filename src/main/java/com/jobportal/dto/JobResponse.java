package com.jobportal.dto;

import com.jobportal.entity.Job;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobResponse {
    private Long id;
    private String title;
    private String description;
    private String location;
    private BigDecimal salary;
    private String category;
    private Job.JobStatus status;
    private Long employerId;
    private String employerName;
    private LocalDateTime createdAt;
    
    public static JobResponse fromJob(Job job) {
        JobResponse response = new JobResponse();
        response.setId(job.getId());
        response.setTitle(job.getTitle());
        response.setDescription(job.getDescription());
        response.setLocation(job.getLocation());
        response.setSalary(job.getSalary());
        response.setCategory(job.getCategory());
        response.setStatus(job.getStatus());
        response.setEmployerId(job.getEmployer().getId());
        response.setEmployerName(job.getEmployer().getName());
        response.setCreatedAt(job.getCreatedAt());
        return response;
    }
}

