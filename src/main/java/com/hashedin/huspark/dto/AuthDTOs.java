package com.hashedin.huspark.dto;

import com.hashedin.huspark.constants.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class AuthDTOs {

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AdminRegisterRequest {
        @NotBlank(message = "Phone number is required")
        @Pattern(regexp = "^\\d{10}$", message = "Phone must be 10 digits")
        private String phone;
        private String email;
        @NotBlank(message = "Full name is required")
        private String fullName;
        @NotBlank(message = "Password is required")
        private String password;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PublicRegisterRequest {
        @NotBlank(message = "Phone number is required")
        @Pattern(regexp = "^\\d{10}$", message = "Phone must be 10 digits")
        private String phone;
        private String email;
        @NotBlank(message = "Full name is required")
        private String fullName;
        @NotBlank(message = "Password is required")
        private String password;
        @NotNull(message = "Role is required")
        private Role role; // CUSTOMER or EXPERT
    }

    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AdminLoginRequest {
        @NotBlank(message = "Full name is required")
        private String fullName;
        @NotBlank(message = "Password is required")
        private String password;

        public String getFullName() {
            return fullName;
        }

        public void setFullName(String fullName) {
            this.fullName = fullName;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }

    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PublicLoginRequest {
        @NotBlank(message = "Full name is required")
        private String fullName;
        @NotBlank(message = "Password is required")
        private String password;
        @NotNull(message = "Role is required")
        private Role role;

        public String getFullName() {
            return fullName;
        }

        public void setFullName(String fullName) {
            this.fullName = fullName;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public Role getRole() {
            return role;
        }

        public void setRole(Role role) {
            this.role = role;
        }
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TokenResponse {
        private String accessToken;
        private String refreshToken;
    }
}
