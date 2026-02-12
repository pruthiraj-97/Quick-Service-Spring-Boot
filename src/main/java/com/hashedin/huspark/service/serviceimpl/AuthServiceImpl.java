package com.hashedin.huspark.service.serviceimpl;

import com.hashedin.huspark.constants.Role;
import com.hashedin.huspark.dto.AuthDTOs.*;
import com.hashedin.huspark.model.User;
import com.hashedin.huspark.repository.UserRepository;
import com.hashedin.huspark.service.AuthService;
import com.hashedin.huspark.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Collections;

@org.springframework.stereotype.Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;

    @Override
    public void registerAdmin(AdminRegisterRequest request) {
        saveUser(request.getPhone(), request.getEmail(), request.getFullName(), request.getPassword(), Role.ROLE_ADMIN);
    }

    @Override
    public void registerPublic(PublicRegisterRequest request) {
        if (request.getRole() == Role.ROLE_ADMIN) {
            throw new RuntimeException("Cannot register ADMIN through public route");
        }
        saveUser(request.getPhone(), request.getEmail(), request.getFullName(), request.getPassword(),
                request.getRole());
    }

    @Override
    public TokenResponse loginAdmin(AdminLoginRequest request) {
        return authenticateAndGenerateToken(request.getFullName(), request.getPassword(), Role.ROLE_ADMIN);
    }

    @Override
    public TokenResponse loginPublic(PublicLoginRequest request) {
        if (request.getRole() == Role.ROLE_ADMIN) {
            throw new RuntimeException("Cannot login ADMIN through public route");
        }
        return authenticateAndGenerateToken(request.getFullName(), request.getPassword(), request.getRole());
    }

    private void saveUser(String phone, String email, String fullName, String password, Role role) {
        log.info("Registering user with phone: {} and role: {}", phone, role);
        if (userRepository.existsByPhone(phone)) {
            throw new RuntimeException("Phone number already registered");
        }
        if (userRepository.existsByFullName(fullName)) {
            throw new RuntimeException("Full name already registered");
        }
        User user = User.builder()
                .phone(phone)
                .email(email)
                .fullName(fullName)
                .password(passwordEncoder.encode(password))
                .role(role)
                .build();
        userRepository.save(user);
    }

    private TokenResponse authenticateAndGenerateToken(String fullName, String password, Role expectedRole) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(fullName, password));

        User user = userRepository.findByFullName(fullName)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getRole() != expectedRole) {
            throw new BadCredentialsException("Invalid role for this login route");
        }

        org.springframework.security.core.userdetails.User userDetails = new org.springframework.security.core.userdetails.User(
                user.getFullName(),
                user.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority(user.getRole().name())));

        return TokenResponse.builder()
                .accessToken(jwtUtils.generateToken(userDetails))
                .refreshToken(null)
                .build();
    }
}
