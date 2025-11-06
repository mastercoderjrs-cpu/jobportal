package com.jobportal.service;

import com.jobportal.dto.JobRequest;
import com.jobportal.dto.JobResponse;
import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import com.jobportal.repository.JobRepository;
import com.jobportal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobService {
    
    @Autowired
    private JobRepository jobRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public JobResponse createJob(Long employerId, JobRequest request) {
        User employer = userRepository.findById(employerId)
                .orElseThrow(() -> new RuntimeException("Employer not found"));
        
        if (!employer.getRole().equals(User.Role.EMPLOYER)) {
            throw new RuntimeException("User is not an employer");
        }
        
        Job job = new Job();
        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setLocation(request.getLocation());
        job.setSalary(request.getSalary());
        job.setCategory(request.getCategory());
        job.setStatus(Job.JobStatus.ACTIVE);
        job.setEmployer(employer);
        
        Job savedJob = jobRepository.save(job);
        return JobResponse.fromJob(savedJob);
    }
    
    public List<JobResponse> getAllJobs() {
        return jobRepository.findAll().stream()
                .map(JobResponse::fromJob)
                .collect(Collectors.toList());
    }
    
    public List<JobResponse> getJobsByEmployer(Long employerId) {
        User employer = userRepository.findById(employerId)
                .orElseThrow(() -> new RuntimeException("Employer not found"));
        
        return jobRepository.findByEmployer(employer).stream()
                .map(JobResponse::fromJob)
                .collect(Collectors.toList());
    }
    
    public JobResponse getJobById(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        return JobResponse.fromJob(job);
    }
    
    public List<JobResponse> getJobsByCategory(String category) {
        return jobRepository.findByCategory(category).stream()
                .map(JobResponse::fromJob)
                .collect(Collectors.toList());
    }
    
    public List<JobResponse> getJobsByLocation(String location) {
        return jobRepository.findByLocation(location).stream()
                .map(JobResponse::fromJob)
                .collect(Collectors.toList());
    }
    
    public JobResponse updateJob(Long jobId, Long employerId, JobRequest request) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        
        if (!job.getEmployer().getId().equals(employerId)) {
            throw new RuntimeException("You are not authorized to update this job");
        }
        
        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setLocation(request.getLocation());
        job.setSalary(request.getSalary());
        job.setCategory(request.getCategory());
        
        Job updatedJob = jobRepository.save(job);
        return JobResponse.fromJob(updatedJob);
    }
    
    public void deleteJob(Long jobId, Long employerId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        
        if (!job.getEmployer().getId().equals(employerId)) {
            throw new RuntimeException("You are not authorized to delete this job");
        }
        
        jobRepository.delete(job);
    }
}

