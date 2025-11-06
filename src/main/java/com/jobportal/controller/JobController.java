package com.jobportal.controller;

import com.jobportal.dto.ApiResponse;
import com.jobportal.dto.JobRequest;
import com.jobportal.dto.JobResponse;
import com.jobportal.service.CustomUserDetailsService;
import com.jobportal.service.JobService;
import com.jobportal.util.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "*")
public class JobController {
    
    @Autowired
    private JobService jobService;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired
    private CustomUserDetailsService userDetailsService;
    
    @PostMapping
    public ResponseEntity<ApiResponse> createJob(
            @Valid @RequestBody JobRequest request,
            @RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.substring(7);
            String email = jwtUtil.extractUsername(token);
            com.jobportal.entity.User user = userDetailsService.loadUserEntityByEmail(email);
            
            JobResponse job = jobService.createJob(user.getId(), request);
            return ResponseEntity.ok(ApiResponse.success("Job created successfully", job));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping
    public ResponseEntity<ApiResponse> getAllJobs(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String location) {
        try {
            List<JobResponse> jobs;
            if (category != null && location != null) {
                jobs = jobService.getJobsByCategory(category);
                jobs = jobs.stream()
                    .filter(j -> j.getLocation().equalsIgnoreCase(location))
                    .toList();
            } else if (category != null) {
                jobs = jobService.getJobsByCategory(category);
            } else if (location != null) {
                jobs = jobService.getJobsByLocation(location);
            } else {
                jobs = jobService.getAllJobs();
            }
            return ResponseEntity.ok(ApiResponse.success("Jobs retrieved successfully", jobs));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getJobById(@PathVariable Long id) {
        try {
            JobResponse job = jobService.getJobById(id);
            return ResponseEntity.ok(ApiResponse.success("Job retrieved successfully", job));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateJob(
            @PathVariable Long id,
            @Valid @RequestBody JobRequest request,
            @RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.substring(7);
            String email = jwtUtil.extractUsername(token);
            com.jobportal.entity.User user = userDetailsService.loadUserEntityByEmail(email);
            
            JobResponse job = jobService.updateJob(id, user.getId(), request);
            return ResponseEntity.ok(ApiResponse.success("Job updated successfully", job));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteJob(
            @PathVariable Long id,
            @RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.substring(7);
            String email = jwtUtil.extractUsername(token);
            com.jobportal.entity.User user = userDetailsService.loadUserEntityByEmail(email);
            
            jobService.deleteJob(id, user.getId());
            return ResponseEntity.ok(ApiResponse.success("Job deleted successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping("/employer/my-jobs")
    public ResponseEntity<ApiResponse> getMyJobs(@RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.substring(7);
            String email = jwtUtil.extractUsername(token);
            com.jobportal.entity.User user = userDetailsService.loadUserEntityByEmail(email);
            
            List<JobResponse> jobs = jobService.getJobsByEmployer(user.getId());
            return ResponseEntity.ok(ApiResponse.success("Jobs retrieved successfully", jobs));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        }
    }
}

