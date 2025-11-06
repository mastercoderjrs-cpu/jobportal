package com.jobportal.service;

import com.jobportal.dto.ApplicationResponse;
import com.jobportal.entity.Application;
import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import com.jobportal.repository.ApplicationRepository;
import com.jobportal.repository.JobRepository;
import com.jobportal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApplicationService {
    
    @Autowired
    private ApplicationRepository applicationRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private JobRepository jobRepository;
    
    @Autowired
    private MailService mailService;
    
    public ApplicationResponse applyToJob(Long userId, Long jobId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        
        if (!user.getVerified()) {
            throw new RuntimeException("Please verify your email before applying");
        }
        
        if (!job.getStatus().equals(Job.JobStatus.ACTIVE)) {
            throw new RuntimeException("This job is no longer active");
        }
        
        if (applicationRepository.existsByUserAndJob(user, job)) {
            throw new RuntimeException("You have already applied for this job");
        }
        
        Application application = new Application();
        application.setUser(user);
        application.setJob(job);
        application.setStatus(Application.ApplicationStatus.PENDING);
        
        Application savedApplication = applicationRepository.save(application);
        return ApplicationResponse.fromApplication(savedApplication);
    }
    
    public List<ApplicationResponse> getUserApplications(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        return applicationRepository.findByUser(user).stream()
                .map(ApplicationResponse::fromApplication)
                .collect(Collectors.toList());
    }
    
    public List<ApplicationResponse> getJobApplications(Long jobId, Long employerId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        
        if (!job.getEmployer().getId().equals(employerId)) {
            throw new RuntimeException("You are not authorized to view these applications");
        }
        
        return applicationRepository.findByJob(job).stream()
                .map(ApplicationResponse::fromApplication)
                .collect(Collectors.toList());
    }
    
    public ApplicationResponse updateApplicationStatus(Long applicationId, Long employerId, String status) {
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        
        Job job = application.getJob();
        if (!job.getEmployer().getId().equals(employerId)) {
            throw new RuntimeException("You are not authorized to update this application");
        }
        
        Application.ApplicationStatus applicationStatus;
        try {
            applicationStatus = Application.ApplicationStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid status. Must be ACCEPTED or REJECTED");
        }
        
        if (!applicationStatus.equals(Application.ApplicationStatus.ACCEPTED) && 
            !applicationStatus.equals(Application.ApplicationStatus.REJECTED)) {
            throw new RuntimeException("Status must be ACCEPTED or REJECTED");
        }
        
        application.setStatus(applicationStatus);
        Application updatedApplication = applicationRepository.save(application);
        
        // Send email notification
        User applicant = application.getUser();
        if (applicationStatus.equals(Application.ApplicationStatus.ACCEPTED)) {
            mailService.sendApplicationStatusEmail(
                applicant.getEmail(),
                applicant.getName(),
                job.getTitle(),
                "ACCEPTED"
            );
        } else {
            mailService.sendApplicationStatusEmail(
                applicant.getEmail(),
                applicant.getName(),
                job.getTitle(),
                "REJECTED"
            );
        }
        
        return ApplicationResponse.fromApplication(updatedApplication);
    }
}

