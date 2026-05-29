package com.jobportal.backend.service;

import com.jobportal.backend.dto.request.ApplyJobRequest;

public interface ApplicationService {

    String applyJob(ApplyJobRequest request);
}
