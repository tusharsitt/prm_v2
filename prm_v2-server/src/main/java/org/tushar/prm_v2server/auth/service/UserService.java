package org.tushar.prm_v2server.auth.service;

import java.time.LocalDate;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tushar.prm_v2server.auth.dto.request.ChangePasswordRequest;
import org.tushar.prm_v2server.auth.dto.response.AuthResponse;
import org.tushar.prm_v2server.auth.dto.response.UserResponse;
import org.tushar.prm_v2server.auth.entity.User;
import org.tushar.prm_v2server.auth.exception.InvalidCurrentPasswordException;
import org.tushar.prm_v2server.auth.exception.UserNotFoundException;
import org.tushar.prm_v2server.auth.mapper.UserMapper;
import org.tushar.prm_v2server.auth.repository.UserRepository;
import org.tushar.prm_v2server.auth.util.JwtUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    // TODO_READ_FROM_CONFIG: read this from SystemConfig once that feature exists, instead of hardcoding it.
    private static final int PASSWORD_EXPIRY_DAYS = 30;

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final UserMapper userMapper;

    public UserResponse getCurrentUser(User currentUser) {
        return userMapper.toResponse(currentUser);
    }

    @Transactional
    public void deactivateUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        user.setIsActive(false);
        userRepository.save(user);
        // TODO: end this user's active allocations once the Allocation feature exists.
    }

    @Transactional
    public AuthResponse changePassword(User currentUser, ChangePasswordRequest request) {
        if (!passwordEncoder.matches(request.currentPassword(), currentUser.getPasswordHash())) {
            throw new InvalidCurrentPasswordException();
        }
        currentUser.setPasswordHash(passwordEncoder.encode(request.newPassword()));
        currentUser.setPasswordExpiryDate(LocalDate.now().plusDays(PASSWORD_EXPIRY_DAYS));
        userRepository.save(currentUser);

        String accessToken = jwtUtil.generateToken(currentUser, false);
        return new AuthResponse(accessToken, "Bearer", false);
    }
}
