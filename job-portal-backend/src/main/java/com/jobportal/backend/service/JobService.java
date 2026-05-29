package com.jobportal.backend.service;

import java.util.List;

import com.jobportal.backend.dto.request.JobRequest;
import com.jobportal.backend.entity.Job;

public interface JobService {

    Job createJob(JobRequest request);

    List<Job> getAllJobs();
}
