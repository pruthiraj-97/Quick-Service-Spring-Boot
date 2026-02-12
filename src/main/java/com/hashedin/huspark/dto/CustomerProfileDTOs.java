package com.hashedin.huspark.dto;

import jakarta.validation.constraints.Email;
import lombok.*;

public class CustomerProfileDTOs {

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProfileResponse {
        private String fullName;

        @com.fasterxml.jackson.databind.annotation.JsonSerialize(using = com.hashedin.huspark.util.PIIMaskingSerializer.class)
        private String email;

        @com.fasterxml.jackson.databind.annotation.JsonSerialize(using = com.hashedin.huspark.util.PIIMaskingSerializer.class)
        private String phone;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProfileUpdateRequest {
        private String fullName;

        @Email(message = "Invalid email format")
        private String email;

        private String phone;
    }
}
