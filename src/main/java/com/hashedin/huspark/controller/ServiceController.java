package com.hashedin.huspark.controller;

import com.hashedin.huspark.dto.ServiceResponse;
import com.hashedin.huspark.service.ServiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/services")
@RequiredArgsConstructor
public class ServiceController {

    private final ServiceService serviceService;

    @GetMapping
    public ResponseEntity<Page<ServiceResponse>> getAllServices(
            @RequestParam(required = false) String q,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id,asc") String sort) {

        String[] sortParams = sort.split(",");
        String property = sortParams[0];

        // Map sort aliases
        if ("priceAsc".equalsIgnoreCase(property))
            property = "basePrice";
        if ("priceDesc".equalsIgnoreCase(property))
            property = "basePrice"; // Direction handled below

        Sort.Direction direction = sortParams.length > 1 && "desc".equalsIgnoreCase(sortParams[1])
                ? Sort.Direction.DESC
                : Sort.Direction.ASC;

        // Handle specific requirement aliases: priceAsc | priceDesc
        if ("priceAsc".equalsIgnoreCase(sort)) {
            property = "basePrice";
            direction = Sort.Direction.ASC;
        } else if ("priceDesc".equalsIgnoreCase(sort)) {
            property = "basePrice";
            direction = Sort.Direction.DESC;
        }

        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, property));
        return ResponseEntity.ok(serviceService.getAllServices(q, pageable));
    }

    @GetMapping("/{serviceId}")
    public ResponseEntity<ServiceResponse> getServiceById(@PathVariable Long serviceId) {
        return ResponseEntity.ok(serviceService.getServiceById(serviceId));
    }
}
