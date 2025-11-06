package com.jobportal.dto;

import com.jobportal.entity.Application;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationResponse {
    private Long id;
    private Long userId;
    private String userName;
    private String userEmail;
    private Long jobId;
    private String jobTitle;
    private Application.ApplicationStatus status;
    private LocalDateTime appliedDate;
    
    public static ApplicationResponse fromApplication(Application application) {
        ApplicationResponse response = new ApplicationResponse();
        response.setId(application.getId());
        response.setUserId(application.getUser().getId());
        response.setUserName(application.getUser().getName());
        response.setUserEmail(application.getUser().getEmail());
        response.setJobId(application.getJob().getId());
        response.setJobTitle(application.getJob().getTitle());
        response.setStatus(application.getStatus());
        response.setAppliedDate(application.getAppliedDate());
        return response;
    }
}

