package com.hashedin.huspark.controller;

import com.hashedin.huspark.dto.ExpertDTOs.ExpertOnboardingRequest;
import com.hashedin.huspark.dto.ExpertDTOs.JobStartRequest;
import com.hashedin.huspark.dto.ExpertDTOs.JobCompleteRequest;
import com.hashedin.huspark.service.ExpertService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/expert")
@RequiredArgsConstructor
public class ExpertController {

    private final ExpertService expertService;

    @PostMapping("/onboarding")
    public ResponseEntity<Void> onboard(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody ExpertOnboardingRequest request) {
        expertService.onboard(userDetails.getUsername(), request);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/jobs/{bookingId}/accept")
    public ResponseEntity<Void> acceptJob(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long bookingId) {
        try {
            expertService.acceptJob(userDetails.getUsername(), bookingId);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            if (e.getMessage().contains("already assigned")) {
                return ResponseEntity.status(409).build();
            }
            throw e;
        }
    }

    @PostMapping("/jobs/{bookingId}/decline")
    public ResponseEntity<Void> declineJob(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long bookingId) {
        expertService.declineJob(userDetails.getUsername(), bookingId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/jobs/{bookingId}/arrived")
    public ResponseEntity<Void> markArrived(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long bookingId) {
        expertService.markArrived(userDetails.getUsername(), bookingId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/jobs/{bookingId}/start")
    public ResponseEntity<Void> startJob(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long bookingId,
            @Valid @RequestBody JobStartRequest request) {
        expertService.startJob(userDetails.getUsername(), bookingId, request);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/jobs/{bookingId}/complete")
    public ResponseEntity<Void> completeJob(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long bookingId,
            @Valid @RequestBody JobCompleteRequest request) {
        expertService.completeJob(userDetails.getUsername(), bookingId, request);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/jobs/{bookingId}/issue")
    public ResponseEntity<Void> reportIssue(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long bookingId,
            @RequestBody java.util.Map<String, String> body) {
        expertService.reportIssue(userDetails.getUsername(), bookingId, body.get("description"));
        return ResponseEntity.noContent().build();
    }
}
