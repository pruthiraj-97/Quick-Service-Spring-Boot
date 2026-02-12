package com.hashedin.huspark.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

public class BookingDTOs {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BookingRequest {
        @NotNull(message = "Service ID is required")
        private Long serviceId;

        @NotNull(message = "Address ID is required")
        private Long addressId;

        private LocalDateTime scheduledStartTime; // Null if ASAP
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BookingResponse {
        private Long id;
        private String serviceName;
        private String categoryName;
        private String status;
        private String address;
        private String etaRange;
        private LocalDateTime scheduledStartTime;
        private Double totalAmount;
        private LocalDateTime createdAt;
    }
}
