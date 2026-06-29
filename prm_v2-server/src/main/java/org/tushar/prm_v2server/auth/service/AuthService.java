package org.tushar.prm_v2server.auth.service;

import java.time.LocalDate;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tushar.prm_v2server.auth.dto.request.LoginRequest;
import org.tushar.prm_v2server.auth.dto.request.RegisterRequest;
import org.tushar.prm_v2server.auth.dto.response.AuthResponse;
import org.tushar.prm_v2server.auth.dto.response.UserResponse;
import org.tushar.prm_v2server.auth.entity.Role;
import org.tushar.prm_v2server.auth.entity.User;
import org.tushar.prm_v2server.auth.entity.UserRole;
import org.tushar.prm_v2server.auth.event.UserRegisteredEvent;
import org.tushar.prm_v2server.auth.exception.DuplicateEmailException;
import org.tushar.prm_v2server.auth.exception.DuplicateUsernameException;
import org.tushar.prm_v2server.auth.exception.RoleNotFoundException;
import org.tushar.prm_v2server.auth.mapper.UserMapper;
import org.tushar.prm_v2server.auth.repository.RoleRepository;
import org.tushar.prm_v2server.auth.repository.UserRepository;
import org.tushar.prm_v2server.auth.repository.UserRoleRepository;
import org.tushar.prm_v2server.auth.util.JwtUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final JwtUtil jwtUtil;
    private final ApplicationEventPublisher applicationEventPublisher;

    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password()));
        User user = (User) authentication.getPrincipal();
        boolean mustChangePassword = user.isPasswordExpired();
        String accessToken = jwtUtil.generateToken(user, mustChangePassword);
        return new AuthResponse(accessToken, "Bearer", mustChangePassword);
    }

    @Transactional
    public UserResponse register(RegisterRequest request, User actingAdmin) {
        if (userRepository.existsByUsername(request.username())) {
            throw new DuplicateUsernameException(request.username());
        }
        if (userRepository.existsByEmail(request.email())) {
            throw new DuplicateEmailException(request.email());
        }
        Role role = roleRepository.findById(request.roleId())
                .orElseThrow(() -> new RoleNotFoundException(request.roleId()));

        User user = userMapper.toEntity(request);
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        user.setIsActive(true);
        user.setPasswordExpiryDate(LocalDate.now().minusDays(1));
        userRepository.save(user);

        UserRole userRole = new UserRole(user, role);
        userRole.setCreatedBy(actingAdmin);
        userRoleRepository.save(userRole);
        user.getUserRoles().add(userRole);

        applicationEventPublisher.publishEvent(
                new UserRegisteredEvent(this, user, role, request.department()));

        return userMapper.toResponse(user);
    }
}
