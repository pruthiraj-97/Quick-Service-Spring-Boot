package com.hashedin.huspark.dto;

import com.hashedin.huspark.constants.PaymentStatus;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

public class PaymentDTOs {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PaymentRequest {
        @NotNull(message = "Booking ID is required")
        private Long bookingId;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PaymentConfirmRequest {
        @NotNull(message = "Outcome status is required")
        private PaymentStatus status; // SUCCEEDED or FAILED
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PaymentResponse {
        private Long id;
        private Long bookingId;
        private Double amount;
        private String status;
        private String transactionId;
        private LocalDateTime createdAt;
    }
}
