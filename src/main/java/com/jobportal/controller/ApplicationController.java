package com.jobportal.controller;

import com.jobportal.dto.ApiResponse;
import com.jobportal.dto.ApplicationRequest;
import com.jobportal.dto.ApplicationResponse;
import com.jobportal.dto.StatusUpdateRequest;
import com.jobportal.service.ApplicationService;
import com.jobportal.service.CustomUserDetailsService;
import com.jobportal.util.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/apply")
@CrossOrigin(origins = "*")
public class ApplicationController {
    
    @Autowired
    private ApplicationService applicationService;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired
    private CustomUserDetailsService userDetailsService;
    
    @PostMapping
    public ResponseEntity<ApiResponse> applyToJob(
            @Valid @RequestBody ApplicationRequest request,
            @RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.substring(7);
            String email = jwtUtil.extractUsername(token);
            com.jobportal.entity.User user = userDetailsService.loadUserEntityByEmail(email);
            
            ApplicationResponse application = applicationService.applyToJob(user.getId(), request.getJobId());
            return ResponseEntity.ok(ApiResponse.success("Application submitted successfully", application));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping("/user/{id}")
    public ResponseEntity<ApiResponse> getUserApplications(@PathVariable Long id) {
        try {
            List<ApplicationResponse> applications = applicationService.getUserApplications(id);
            return ResponseEntity.ok(ApiResponse.success("Applications retrieved successfully", applications));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping("/my-applications")
    public ResponseEntity<ApiResponse> getMyApplications(@RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.substring(7);
            String email = jwtUtil.extractUsername(token);
            com.jobportal.entity.User user = userDetailsService.loadUserEntityByEmail(email);
            
            List<ApplicationResponse> applications = applicationService.getUserApplications(user.getId());
            return ResponseEntity.ok(ApiResponse.success("Applications retrieved successfully", applications));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping("/job/{id}")
    public ResponseEntity<ApiResponse> getJobApplications(
            @PathVariable Long id,
            @RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.substring(7);
            String email = jwtUtil.extractUsername(token);
            com.jobportal.entity.User user = userDetailsService.loadUserEntityByEmail(email);
            
            List<ApplicationResponse> applications = applicationService.getJobApplications(id, user.getId());
            return ResponseEntity.ok(ApiResponse.success("Applications retrieved successfully", applications));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @PutMapping("/{id}/status")
    public ResponseEntity<ApiResponse> updateApplicationStatus(
            @PathVariable Long id,
            @Valid @RequestBody StatusUpdateRequest request,
            @RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.substring(7);
            String email = jwtUtil.extractUsername(token);
            com.jobportal.entity.User user = userDetailsService.loadUserEntityByEmail(email);
            
            ApplicationResponse application = applicationService.updateApplicationStatus(
                id, user.getId(), request.getStatus());
            return ResponseEntity.ok(ApiResponse.success("Application status updated successfully", application));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        }
    }
}

