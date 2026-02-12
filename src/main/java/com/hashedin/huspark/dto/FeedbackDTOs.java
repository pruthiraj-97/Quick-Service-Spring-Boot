package com.hashedin.huspark.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

public class FeedbackDTOs {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RatingRequest {
        @NotNull(message = "Stars are required")
        @Min(1)
        @Max(5)
        private Integer stars;

        private String comment;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TicketRequest {
        @NotBlank(message = "Subject is required")
        private String subject;

        @NotBlank(message = "Description is required")
        private String description;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RatingResponse {
        private Long id;
        private Long bookingId;
        private Integer stars;
        private String comment;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TicketResponse {
        private Long id;
        private String subject;
        private String description;
        private String status;
        private LocalDateTime createdAt;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ReceiptResponse {
        private Long bookingId;
        private String serviceName;
        private Double amount;
        private String paymentStatus;
        private LocalDateTime paidAt;
        private String customerName;
    }
}
