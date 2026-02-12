package com.hashedin.huspark.dto;

import lombok.*;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceResponse {
    private Long id;
    private String name;
    private String description;
    private Double basePrice;
    private String categoryName;
    private List<AddonResponse> addons;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AddonResponse {
        private Long id;
        private String name;
        private Double price;
    }
}
