package com.jobportal.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobportal.backend.entity.Job;

public interface JobRepository extends JpaRepository<Job, Long> {

    // Used to fetch jobs posted by a specific employer
    List<Job> findByEmployerId(Long employerId);
    
    long countByEmployerId(Long employerId);
}
