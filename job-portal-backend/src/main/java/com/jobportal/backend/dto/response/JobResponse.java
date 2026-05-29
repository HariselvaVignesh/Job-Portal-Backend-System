package com.jobportal.backend.dto.response;

import com.jobportal.backend.entity.JobStatus;

public class JobResponse {
    private Long id;
    private String title;
    private String description;
    private String location;
    private JobStatus status;
    private String employerName;
    private Long employerId;
    
    // Constructors
    public JobResponse() {}
    
    public JobResponse(Long id, String title, String description, String location, 
                      JobStatus status, String employerName, Long employerId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.location = location;
        this.status = status;
        this.employerName = employerName;
        this.employerId = employerId;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public JobStatus getStatus() { return status; }
    public void setStatus(JobStatus status) { this.status = status; }
    
    public String getEmployerName() { return employerName; }
    public void setEmployerName(String employerName) { this.employerName = employerName; }
    
    public Long getEmployerId() { return employerId; }
    public void setEmployerId(Long employerId) { this.employerId = employerId; }
}