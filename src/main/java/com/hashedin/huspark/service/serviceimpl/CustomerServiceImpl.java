package com.hashedin.huspark.service.serviceimpl;

import com.hashedin.huspark.dto.AddressDTOs.AddressRequest;
import com.hashedin.huspark.dto.AddressDTOs.AddressResponse;
import com.hashedin.huspark.dto.CustomerProfileDTOs.ProfileResponse;
import com.hashedin.huspark.dto.CustomerProfileDTOs.ProfileUpdateRequest;
import com.hashedin.huspark.exceptions.ResourceNotFoundException;
import com.hashedin.huspark.model.Address;
import com.hashedin.huspark.model.User;
import com.hashedin.huspark.repository.AddressRepository;
import com.hashedin.huspark.repository.UserRepository;
import com.hashedin.huspark.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@org.springframework.stereotype.Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final UserRepository userRepository;
    private final AddressRepository addressRepository;

    @Override
    public ProfileResponse getProfile(String fullName) {
        User user = userRepository.findByFullName(fullName)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return mapToProfileResponse(user);
    }

    @Override
    @Transactional
    public ProfileResponse updateProfile(String fullName, ProfileUpdateRequest request) {
        User user = userRepository.findByFullName(fullName)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (request.getFullName() != null)
            user.setFullName(request.getFullName());
        if (request.getEmail() != null)
            user.setEmail(request.getEmail());
        if (request.getPhone() != null)
            user.setPhone(request.getPhone());

        userRepository.save(user);
        return mapToProfileResponse(user);
    }

    @Override
    public List<AddressResponse> getAddresses(String fullName) {
        User user = userRepository.findByFullName(fullName)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return addressRepository.findByUser(user).stream()
                .map(this::mapToAddressResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public AddressResponse addAddress(String fullName, AddressRequest request) {
        User user = userRepository.findByFullName(fullName)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Address address = Address.builder()
                .street(request.getStreet())
                .city(request.getCity())
                .state(request.getState())
                .zipCode(request.getZipCode())
                .user(user)
                .build();

        Address saved = addressRepository.save(address);
        return mapToAddressResponse(saved);
    }

    private ProfileResponse mapToProfileResponse(User user) {
        return ProfileResponse.builder()
                .fullName(user.getFullName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .build();
    }

    private AddressResponse mapToAddressResponse(Address address) {
        return AddressResponse.builder()
                .id(address.getId())
                .street(address.getStreet())
                .city(address.getCity())
                .state(address.getState())
                .zipCode(address.getZipCode())
                .build();
    }
}
