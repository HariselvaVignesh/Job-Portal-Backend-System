package com.jobportal.backend.service.impl;

import org.springframework.stereotype.Service;

import com.jobportal.backend.dto.request.ApplyJobRequest;
import com.jobportal.backend.entity.Job;
import com.jobportal.backend.entity.JobApplication;
import com.jobportal.backend.entity.Role;
import com.jobportal.backend.entity.User;
import com.jobportal.backend.repository.JobApplicationRepository;
import com.jobportal.backend.repository.JobRepository;
import com.jobportal.backend.service.ApplicationService;
import com.jobportal.backend.service.UserService;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    private final JobRepository jobRepository;
    private final JobApplicationRepository applicationRepository;
    private final UserService userService;

    public ApplicationServiceImpl(JobRepository jobRepository,
                                  JobApplicationRepository applicationRepository,
                                  UserService userService) {
        this.jobRepository = jobRepository;
        this.applicationRepository = applicationRepository;
        this.userService = userService;
    }

    @Override
    public String applyJob(ApplyJobRequest request) {
        User user = userService.getCurrentUser();

        if (!user.getRole().equals(Role.USER)) {
            throw new com.jobportal.backend.exception.UnauthorizedException(
                "Only job seekers (USER role) can apply for jobs. Your role is: " + user.getRole()
            );
        }

        Job job = jobRepository.findById(request.getJobId())
            .orElseThrow(() -> new com.jobportal.backend.exception.ResourceNotFoundException(
                "Job not found with id: " + request.getJobId()
            ));

        if (job.getStatus() != com.jobportal.backend.entity.JobStatus.OPEN) {
            throw new com.jobportal.backend.exception.UnauthorizedException(
                "This job is no longer accepting applications"
            );
        }

        // DB check instead of stream anyMatch
        boolean alreadyApplied =
            applicationRepository.existsByApplicantIdAndJobId(
                user.getId(),
                job.getId()
            );

        if (alreadyApplied) {
            throw new com.jobportal.backend.exception.UnauthorizedException(
                "You have already applied for this job"
            );
        }

        JobApplication application = new JobApplication();
        application.setApplicant(user);
        application.setJob(job);
        application.setResumeUrl(request.getResumeUrl());

        applicationRepository.save(application);

        return "Job applied successfully";
    }

}