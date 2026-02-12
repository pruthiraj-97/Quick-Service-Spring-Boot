package com.hashedin.huspark.controller;

import com.hashedin.huspark.dto.AdminDTOs.UserSummaryResponse;
import com.hashedin.huspark.dto.AdminDTOs.RoleUpdateRequest;
import com.hashedin.huspark.dto.ServiceResponse;
import com.hashedin.huspark.service.AdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/users")
    public ResponseEntity<Page<UserSummaryResponse>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(adminService.getAllUsers(pageable));
    }

    @PatchMapping("/users/{userId}/roles")
    public ResponseEntity<UserSummaryResponse> updateRole(
            @PathVariable Long userId,
            @Valid @RequestBody RoleUpdateRequest request) {
        return ResponseEntity.ok(adminService.updateRole(userId, request));
    }

    @PostMapping("/experts/{expertId}/approve")
    public ResponseEntity<Void> approveExpert(@PathVariable Long expertId) {
        adminService.approveExpert(expertId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/experts/{expertId}/reject")
    public ResponseEntity<Void> rejectExpert(@PathVariable Long expertId) {
        adminService.rejectExpert(expertId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/categories")
    public ResponseEntity<Void> createCategory(@RequestBody java.util.Map<String, String> body) {
        adminService.createCategory(body.get("name"));
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/services")
    public ResponseEntity<ServiceResponse> createService(@RequestBody java.util.Map<String, Object> body) {
        Long categoryId = Long.valueOf(body.get("categoryId").toString());
        String name = body.get("name").toString();
        String description = body.get("description").toString();
        Double basePrice = Double.valueOf(body.get("basePrice").toString());

        return ResponseEntity.ok(adminService.createService(categoryId, name, description, basePrice));
    }
}
