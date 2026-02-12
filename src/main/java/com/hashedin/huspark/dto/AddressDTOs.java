package com.hashedin.huspark.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

public class AddressDTOs {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AddressRequest {
        @NotBlank(message = "Street is required")
        private String street;

        @NotBlank(message = "City is required")
        private String city;

        @NotBlank(message = "State is required")
        private String state;

        @NotBlank(message = "Zip code is required")
        private String zipCode;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AddressResponse {
        private Long id;
        private String street;
        private String city;
        private String state;
        private String zipCode;
    }
}
