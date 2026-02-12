package com.hashedin.huspark.service.serviceimpl;

import com.hashedin.huspark.dto.AdminDTOs.UserSummaryResponse;
import com.hashedin.huspark.dto.AdminDTOs.RoleUpdateRequest;
import com.hashedin.huspark.dto.ServiceResponse;
import com.hashedin.huspark.exceptions.ResourceNotFoundException;
import com.hashedin.huspark.model.Category;
import com.hashedin.huspark.model.Service;
import com.hashedin.huspark.model.User;
import com.hashedin.huspark.repository.CategoryRepository;
import com.hashedin.huspark.repository.ServiceRepository;
import com.hashedin.huspark.repository.UserRepository;
import com.hashedin.huspark.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;

@org.springframework.stereotype.Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final ServiceRepository serviceRepository;

    @Override
    public Page<UserSummaryResponse> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable).map(this::mapToUserSummary);
    }

    @Override
    @Transactional
    public UserSummaryResponse updateRole(Long userId, RoleUpdateRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        user.setRole(request.getRole());
        userRepository.save(user);
        return mapToUserSummary(user);
    }

    @Override
    @Transactional
    public void approveExpert(Long expertId) {
        User user = userRepository.findById(expertId)
                .orElseThrow(() -> new ResourceNotFoundException("Expert not found"));
        user.setIsApproved(true);
        userRepository.save(user);
    }

    @Override
    @Transactional
    public void rejectExpert(Long expertId) {
        User user = userRepository.findById(expertId)
                .orElseThrow(() -> new ResourceNotFoundException("Expert not found"));
        user.setIsApproved(false);
        userRepository.save(user);
    }

    @Override
    @Transactional
    public void createCategory(String name) {
        Category category = Category.builder().name(name).build();
        categoryRepository.save(category);
    }

    @Override
    @Transactional
    public ServiceResponse createService(Long categoryId, String name, String description, Double basePrice) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        Service service = Service.builder()
                .name(name)
                .description(description)
                .basePrice(basePrice)
                .category(category)
                .build();

        Service saved = serviceRepository.save(service);
        return ServiceResponse.builder()
                .id(saved.getId())
                .name(saved.getName())
                .description(saved.getDescription())
                .basePrice(saved.getBasePrice())
                .categoryName(category.getName())
                .build();
    }

    private UserSummaryResponse mapToUserSummary(User user) {
        return UserSummaryResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .role(user.getRole().name())
                .isApproved(user.getIsApproved())
                .build();
    }
}
