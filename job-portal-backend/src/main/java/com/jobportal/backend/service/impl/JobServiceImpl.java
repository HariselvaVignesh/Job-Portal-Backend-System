package com.jobportal.backend.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jobportal.backend.dto.request.JobRequest;
import com.jobportal.backend.entity.Job;
import com.jobportal.backend.entity.JobStatus;
import com.jobportal.backend.entity.Role;
import com.jobportal.backend.entity.User;
import com.jobportal.backend.repository.JobRepository;
import com.jobportal.backend.service.JobService;
import com.jobportal.backend.service.UserService;

@Service
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;
    private final UserService userService;

    public JobServiceImpl(JobRepository jobRepository,
                          UserService userService) {
        this.jobRepository = jobRepository;
        this.userService = userService;
    }

    @Override
    public Job createJob(JobRequest request) {
        User employer = userService.getCurrentUser();
        
        // Check if user is an EMPLOYER
        if (!employer.getRole().equals(Role.EMPLOYER)) {
            throw new com.jobportal.backend.exception.UnauthorizedException(
                "Only employers can create jobs. Your role is: " + employer.getRole()
            );
        }

        Job job = new Job();
        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setLocation(request.getLocation());
        job.setStatus(JobStatus.OPEN);
        job.setEmployer(employer);

        return jobRepository.save(job);
    }

    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }
}