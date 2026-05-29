package com.jobportal.backend.dto.response;

public class ApplicationResponse {
    private Long id;
    private String applicantName;
    private String applicantEmail;
    private Long applicantId;
    private String jobTitle;
    private Long jobId;
    private String resumeUrl;
    
    // Constructors
    public ApplicationResponse() {}
    
    public ApplicationResponse(Long id, String applicantName, String applicantEmail, 
                              Long applicantId, String jobTitle, Long jobId, String resumeUrl) {
        this.id = id;
        this.applicantName = applicantName;
        this.applicantEmail = applicantEmail;
        this.applicantId = applicantId;
        this.jobTitle = jobTitle;
        this.jobId = jobId;
        this.resumeUrl = resumeUrl;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getApplicantName() { return applicantName; }
    public void setApplicantName(String applicantName) { this.applicantName = applicantName; }
    
    public String getApplicantEmail() { return applicantEmail; }
    public void setApplicantEmail(String applicantEmail) { this.applicantEmail = applicantEmail; }
    
    public Long getApplicantId() { return applicantId; }
    public void setApplicantId(Long applicantId) { this.applicantId = applicantId; }
    
    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    
    public Long getJobId() { return jobId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }
    
    public String getResumeUrl() { return resumeUrl; }
    public void setResumeUrl(String resumeUrl) { this.resumeUrl = resumeUrl; }
}