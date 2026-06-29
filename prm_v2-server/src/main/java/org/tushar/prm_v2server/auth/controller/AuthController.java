package org.tushar.prm_v2server.auth.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.tushar.prm_v2server.auth.dto.request.LoginRequest;
import org.tushar.prm_v2server.auth.dto.request.RegisterRequest;
import org.tushar.prm_v2server.auth.dto.response.AuthResponse;
import org.tushar.prm_v2server.auth.dto.response.UserResponse;
import org.tushar.prm_v2server.auth.entity.User;
import org.tushar.prm_v2server.auth.service.AuthService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register")
    @PreAuthorize("hasAuthority('CREATE_USER')")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request,
                                                  @AuthenticationPrincipal User actingAdmin) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request, actingAdmin));
    }
}
