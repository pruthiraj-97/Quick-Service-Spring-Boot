package com.hashedin.huspark.service;

import com.hashedin.huspark.constants.Role;
import com.hashedin.huspark.dto.AuthDTOs.*;
import com.hashedin.huspark.model.User;
import com.hashedin.huspark.repository.UserRepository;
import com.hashedin.huspark.service.serviceimpl.AuthServiceImpl;
import com.hashedin.huspark.utils.JwtUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock
    private UserRepository userRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private JwtUtils jwtUtils;
    @Mock
    private AuthenticationManager authenticationManager;

    @InjectMocks
    private AuthServiceImpl authService;

    private AdminRegisterRequest adminRegisterRequest;
    private PublicRegisterRequest publicRegisterRequest;
    private User adminUser;

    @BeforeEach
    void setUp() {
        adminRegisterRequest = AdminRegisterRequest.builder()
                .phone("1234567890")
                .fullName("Admin User")
                .password("password")
                .build();

        publicRegisterRequest = PublicRegisterRequest.builder()
                .phone("0987654321")
                .fullName("Customer User")
                .password("password")
                .role(Role.ROLE_CUSTOMER)
                .build();

        adminUser = User.builder()
                .phone("1234567890")
                .role(Role.ROLE_ADMIN)
                .password("encodedPassword")
                .build();
    }

    @Test
    void registerAdmin_Success() {
        when(userRepository.existsByPhone(any())).thenReturn(false);
        when(passwordEncoder.encode(any())).thenReturn("encodedPassword");

        authService.registerAdmin(adminRegisterRequest);

        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void registerAdmin_PhoneExists_ThrowsException() {
        when(userRepository.existsByPhone(any())).thenReturn(true);

        assertThrows(RuntimeException.class, () -> authService.registerAdmin(adminRegisterRequest));
    }

    @Test
    void registerPublic_Success() {
        when(userRepository.existsByPhone(any())).thenReturn(false);
        when(passwordEncoder.encode(any())).thenReturn("encodedPassword");

        authService.registerPublic(publicRegisterRequest);

        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void registerPublic_AdminRole_ThrowsException() {
        publicRegisterRequest.setRole(Role.ROLE_ADMIN);

        assertThrows(RuntimeException.class, () -> authService.registerPublic(publicRegisterRequest));
    }

    @Test
    void loginAdmin_Success() {
        AdminLoginRequest loginRequest = new AdminLoginRequest("1234567890", "password");
        when(userRepository.findByPhone(any())).thenReturn(Optional.of(adminUser));
        when(jwtUtils.generateToken(any())).thenReturn("mockJwt");

        TokenResponse response = authService.loginAdmin(loginRequest);

        assertNotNull(response);
        assertEquals("mockJwt", response.getAccessToken());
        verify(authenticationManager, times(1)).authenticate(any(UsernamePasswordAuthenticationToken.class));
    }

    @Test
    void loginAdmin_WrongRole_ThrowsException() {
        AdminLoginRequest loginRequest = new AdminLoginRequest("1234567890", "password");
        adminUser.setRole(Role.ROLE_CUSTOMER);
        when(userRepository.findByPhone(any())).thenReturn(Optional.of(adminUser));

        assertThrows(BadCredentialsException.class, () -> authService.loginAdmin(loginRequest));
    }
}
