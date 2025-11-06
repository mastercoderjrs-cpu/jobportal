package com.jobportal.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class JobRequest {
    
    @NotBlank(message = "Title is required")
    private String title;
    
    private String description;
    
    private String location;
    
    private BigDecimal salary;
    
    private String category;
}

