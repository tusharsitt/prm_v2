package com.tushar.prmclient.api.auth;

import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.dto.admin.UserResponse;
import com.tushar.prmclient.dto.auth.AuthResponse;
import com.tushar.prmclient.dto.auth.ChangePasswordRequest;
import com.tushar.prmclient.dto.auth.LoginRequest;

public class AuthApiService {

    private static final String LOGIN_PATH = "/auth/login";
    private static final String CURRENT_USER_PATH = "/users/me";
    private static final String CHANGE_PASSWORD_PATH = "/users/me/password";

    private final AppContext context;

    public AuthApiService(AppContext context) {
        this.context = context;
    }

    public AuthResponse login(String username, String password) {
        return context.getApiClient().post(LOGIN_PATH, new LoginRequest(username, password), AuthResponse.class);
    }

    public AuthResponse changePassword(String currentPassword, String newPassword) {
        return context.getApiClient().put(
                CHANGE_PASSWORD_PATH, new ChangePasswordRequest(currentPassword, newPassword), AuthResponse.class);
    }

    public UserResponse fetchCurrentUser() {
        return context.getApiClient().get(CURRENT_USER_PATH, UserResponse.class);
    }

    public void logout() {
        context.setCurrentUser(null);
        context.setJwtToken(null);
    }
}
