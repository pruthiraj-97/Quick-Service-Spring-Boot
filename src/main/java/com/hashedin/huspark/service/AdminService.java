package com.hashedin.huspark.service;

import com.hashedin.huspark.dto.AdminDTOs.UserSummaryResponse;
import com.hashedin.huspark.dto.AdminDTOs.RoleUpdateRequest;
import com.hashedin.huspark.dto.ServiceResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AdminService {
    Page<UserSummaryResponse> getAllUsers(Pageable pageable);

    UserSummaryResponse updateRole(Long userId, RoleUpdateRequest request);

    void approveExpert(Long expertId);

    void rejectExpert(Long expertId);

    // Catalog
    void createCategory(String name);

    ServiceResponse createService(Long categoryId, String name, String description, Double basePrice);
}
