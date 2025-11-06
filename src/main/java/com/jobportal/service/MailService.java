package com.jobportal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService {
    
    @Autowired
    private JavaMailSender mailSender;
    
    @Value("${spring.mail.username}")
    private String fromEmail;
    
    public void sendVerificationEmail(String to, String verificationToken) {
        String verificationUrl = "http://localhost:8080/api/auth/verify?token=" + verificationToken;
        
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(to);
        message.setSubject("Email Verification - Job Portal");
        message.setText("Hello,\n\nPlease click the following link to verify your email:\n\n" +
                verificationUrl + "\n\nThank you for registering with Job Portal!");
        
        mailSender.send(message);
    }
    
    public void sendApplicationStatusEmail(String to, String userName, String jobTitle, String status) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(to);
        message.setSubject("Application Status Update - " + jobTitle);
        
        String statusMessage = status.equals("ACCEPTED") 
            ? "Congratulations! Your application has been accepted." 
            : "We regret to inform you that your application has been rejected.";
        
        message.setText("Hello " + userName + ",\n\n" +
                "Regarding your application for the position: " + jobTitle + "\n\n" +
                statusMessage + "\n\n" +
                "Thank you for your interest.\n\nBest regards,\nJob Portal Team");
        
        mailSender.send(message);
    }
    
    public void sendSelectionEmail(String to, String userName, String jobTitle, String employerName) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(to);
        message.setSubject("Congratulations! You've been selected - " + jobTitle);
        
        message.setText("Hello " + userName + ",\n\n" +
                "Congratulations! " + employerName + " has selected you for the position: " + jobTitle + "\n\n" +
                "We will contact you soon with further details.\n\n" +
                "Thank you for being part of Job Portal.\n\nBest regards,\nJob Portal Team");
        
        mailSender.send(message);
    }
}

