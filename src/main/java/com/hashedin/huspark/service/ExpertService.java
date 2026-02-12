package com.hashedin.huspark.service;

import com.hashedin.huspark.dto.ExpertDTOs.ExpertOnboardingRequest;
import com.hashedin.huspark.dto.ExpertDTOs.JobStartRequest;
import com.hashedin.huspark.dto.ExpertDTOs.JobCompleteRequest;

public interface ExpertService {
    void onboard(String fullName, ExpertOnboardingRequest request);

    void acceptJob(String fullName, Long bookingId);

    void declineJob(String fullName, Long bookingId);

    void markArrived(String fullName, Long bookingId);

    void startJob(String fullName, Long bookingId, JobStartRequest request);

    void completeJob(String fullName, Long bookingId, JobCompleteRequest request);

    void reportIssue(String fullName, Long bookingId, String description);
}
