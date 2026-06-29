package org.tushar.prm_v2server.profile.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.tushar.prm_v2server.profile.dto.request.AssignManagerRequest;
import org.tushar.prm_v2server.profile.service.ProfileService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    @PutMapping("/userProfile/{employeeId}/managerId")
    @PreAuthorize("hasAuthority('ASSIGN_MANAGER')")
    public ResponseEntity<Void> assignManager(@PathVariable Long employeeId,
                                               @Valid @RequestBody AssignManagerRequest request) {
        profileService.assignManager(employeeId, request.managerId());
        return ResponseEntity.noContent().build();
    }
}
