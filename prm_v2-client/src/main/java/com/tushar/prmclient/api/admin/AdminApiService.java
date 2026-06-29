package com.tushar.prmclient.api.admin;

import java.util.Arrays;
import java.util.List;

import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.dto.admin.RegisterRequest;
import com.tushar.prmclient.dto.admin.RoleResponse;
import com.tushar.prmclient.dto.admin.UserResponse;

public class AdminApiService {

    private static final String REGISTER_PATH = "/auth/register";
    private static final String ROLES_PATH = "/roles";
    private static final String USERS_PATH = "/users";
    private static final String DEACTIVATE_ACTION_SEGMENT = "/actions/deactivate";

    private final AppContext context;

    public AdminApiService(AppContext context) {
        this.context = context;
    }

    public UserResponse createUser(RegisterRequest request) {
        return context.getApiClient().post(REGISTER_PATH, request, UserResponse.class);
    }

    public List<RoleResponse> getAllRoles() {
        RoleResponse[] roles = context.getApiClient().get(ROLES_PATH, RoleResponse[].class);
        return Arrays.asList(roles);
    }

    public void deactivateUser(Long userId) {
        context.getApiClient().post(USERS_PATH + "/" + userId + DEACTIVATE_ACTION_SEGMENT, null, Void.class);
    }
}
