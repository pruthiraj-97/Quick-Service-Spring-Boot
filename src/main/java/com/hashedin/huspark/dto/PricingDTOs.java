package com.hashedin.huspark.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

public class PricingDTOs {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class QuoteRequest {
        @NotNull(message = "Service ID is required")
        private Long serviceId;

        @NotNull(message = "Duration is required")
        @Min(value = 1, message = "Duration must be at least 1 minute")
        private Integer durationMinutes;

        private String couponCode;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class QuoteResponse {
        private Long serviceId;
        private String serviceName;
        private Double basePrice;
        private Double additionalCharges;
        private Double discount;
        private Double totalAmount;
        private Integer durationMinutes;
    }
}
