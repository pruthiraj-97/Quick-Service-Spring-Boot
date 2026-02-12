package com.hashedin.huspark.service;

import com.hashedin.huspark.dto.ServiceResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ServiceService {
    Page<ServiceResponse> getAllServices(String query, Pageable pageable);

    ServiceResponse getServiceById(Long id);
}
