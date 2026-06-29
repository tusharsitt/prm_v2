package org.tushar.prm_v2server.profile.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tushar.prm_v2server.auth.entity.User;
import org.tushar.prm_v2server.auth.repository.UserRepository;
import org.tushar.prm_v2server.profile.entity.UserProfile;
import org.tushar.prm_v2server.profile.exception.InvalidManagerAssignmentException;
import org.tushar.prm_v2server.profile.exception.UserProfileNotFoundException;
import org.tushar.prm_v2server.profile.repository.UserProfileRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private static final String SELF_MANAGER_MESSAGE = "An employee cannot be their own manager";
    private static final String NOT_A_MANAGER_MESSAGE = "The selected user does not hold the Manager role";
    private static final String MANAGER_ROLE_AUTHORITY = "ROLE_Manager";

    private final UserProfileRepository userProfileRepository;

    private final UserRepository userRepository;

    @Transactional
    public void assignManager(Long employeeId, Long managerId) {
        if (employeeId.equals(managerId)) {
            throw new InvalidManagerAssignmentException(SELF_MANAGER_MESSAGE);
        }

        UserProfile employeeProfile = userProfileRepository.findById(employeeId)
                .orElseThrow(() -> new UserProfileNotFoundException(employeeId));
        UserProfile managerProfile = userProfileRepository.findById(managerId)
                .orElseThrow(() -> new UserProfileNotFoundException(managerId));
        requireManagerRole(managerId);

        employeeProfile.setManager(managerProfile);
        userProfileRepository.save(employeeProfile);
    }

    private void requireManagerRole(Long managerId) {
        User manager = userRepository.findById(managerId)
                .orElseThrow(() -> new UserProfileNotFoundException(managerId));
        boolean hasManagerRole = manager.getAuthorities().stream()
                .anyMatch(authority -> MANAGER_ROLE_AUTHORITY.equals(authority.getAuthority()));
        if (!hasManagerRole) {
            throw new InvalidManagerAssignmentException(NOT_A_MANAGER_MESSAGE);
        }
    }
}
