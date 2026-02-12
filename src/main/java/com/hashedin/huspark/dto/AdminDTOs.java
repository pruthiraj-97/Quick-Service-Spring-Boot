package com.hashedin.huspark.dto;

import com.hashedin.huspark.constants.Role;
import jakarta.validation.constraints.NotNull;
import lombok.*;

public class AdminDTOs {

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserSummaryResponse {
        private Long id;
        private String fullName;

        @com.fasterxml.jackson.databind.annotation.JsonSerialize(using = com.hashedin.huspark.util.PIIMaskingSerializer.class)
        private String email;

        private String role;
        private Boolean isApproved;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RoleUpdateRequest {
        @NotNull(message = "Role is required")
        private Role role;
    }
}
