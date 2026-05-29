package com.jobportal.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobportal.backend.entity.JobApplication;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

    // Get all applications for a job
    List<JobApplication> findByJobId(Long jobId);

    // Check if user already applied for a job
    boolean existsByApplicantIdAndJobId(Long applicantId, Long jobId);
}