package com.hashedin.huspark.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

public class ExpertDTOs {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ExpertOnboardingRequest {
        @NotBlank(message = "Skills are required")
        private String skills;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class JobCompleteRequest {
        private Integer actualDurationMinutes;
        private String notes;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class JobStartRequest {
        @NotBlank(message = "OTP is required")
        private String otp;
    }
}
