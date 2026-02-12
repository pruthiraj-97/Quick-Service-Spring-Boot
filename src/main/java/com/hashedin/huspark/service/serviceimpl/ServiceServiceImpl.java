package com.hashedin.huspark.service.serviceimpl;

import com.hashedin.huspark.dto.ServiceResponse;
import com.hashedin.huspark.dto.ServiceResponse.AddonResponse;
import com.hashedin.huspark.exceptions.ResourceNotFoundException;
import com.hashedin.huspark.model.Service;
import com.hashedin.huspark.repository.ServiceRepository;
import com.hashedin.huspark.service.ServiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.stream.Collectors;

@org.springframework.stereotype.Service
@RequiredArgsConstructor
public class ServiceServiceImpl implements ServiceService {

    private final ServiceRepository serviceRepository;

    @Override
    public Page<ServiceResponse> getAllServices(String query, Pageable pageable) {
        Page<Service> services;
        if (query != null && !query.trim().isEmpty()) {
            services = serviceRepository.searchServices(query, pageable);
        } else {
            services = serviceRepository.findAll(pageable);
        }
        return services.map(this::mapToResponse);
    }

    @Override
    public ServiceResponse getServiceById(Long id) {
        Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found with id: " + id));
        return mapToResponse(service);
    }

    private ServiceResponse mapToResponse(Service service) {
        return ServiceResponse.builder()
                .id(service.getId())
                .name(service.getName())
                .description(service.getDescription())
                .basePrice(service.getBasePrice())
                .categoryName(service.getCategory() != null ? service.getCategory().getName() : "Uncategorized")
                .addons(service.getAddons() != null ? service.getAddons().stream()
                        .map(addon -> AddonResponse.builder()
                                .id(addon.getId())
                                .name(addon.getName())
                                .price(addon.getPrice())
                                .build())
                        .collect(Collectors.toList()) : java.util.Collections.emptyList())
                .build();
    }
}
