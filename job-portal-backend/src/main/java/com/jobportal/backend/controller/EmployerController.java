package com.jobportal.backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.backend.entity.Job;
import com.jobportal.backend.entity.JobApplication;
import com.jobportal.backend.entity.User;
import com.jobportal.backend.repository.JobApplicationRepository;
import com.jobportal.backend.repository.JobRepository;
import com.jobportal.backend.service.UserService;

@RestController
@RequestMapping("/api/employers")
public class EmployerController {

    private final UserService userService;
    private final JobRepository jobRepository;
    private final JobApplicationRepository jobApplicationRepository;

    public EmployerController(UserService userService,
                             JobRepository jobRepository,
                             JobApplicationRepository jobApplicationRepository) {
        this.userService = userService;
        this.jobRepository = jobRepository;
        this.jobApplicationRepository = jobApplicationRepository;
    }

    @GetMapping("/my-jobs")
    public ResponseEntity<List<Job>> getMyJobs() {
        User employer = userService.getCurrentUser();

        // DB filtering instead of stream filtering
        List<Job> myJobs = jobRepository.findByEmployerId(employer.getId());

        return ResponseEntity.ok(myJobs);
    }

    @GetMapping("/job/{jobId}/applications")
    public ResponseEntity<List<JobApplication>> getJobApplications(@PathVariable Long jobId) {

        User employer = userService.getCurrentUser();

        Job job = jobRepository.findById(jobId)
            .orElseThrow(() -> new com.jobportal.backend.exception.ResourceNotFoundException(
                "Job not found with id: " + jobId
            ));

        if (!job.getEmployer().getId().equals(employer.getId())) {
            throw new com.jobportal.backend.exception.UnauthorizedException(
                "You can only view applications for your own jobs"
            );
        }

        // DB filtering instead of stream filtering
        List<JobApplication> applications =
                jobApplicationRepository.findByJobId(jobId);

        return ResponseEntity.ok(applications);
    }

    @GetMapping("/dashboard")
    public ResponseEntity<String> employerDashboard() {
        User employer = userService.getCurrentUser();

        // DB count instead of stream count
        long jobCount = jobRepository.countByEmployerId(employer.getId());

        return ResponseEntity.ok(
            "Welcome to Employer Dashboard, " + employer.getName() +
            "! You have posted " + jobCount + " job(s)."
        );
    }
}
