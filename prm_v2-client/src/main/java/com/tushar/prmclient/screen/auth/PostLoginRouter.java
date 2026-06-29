package com.tushar.prmclient.screen.auth;

import com.tushar.prmclient.api.auth.AuthApiService;
import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.context.LoggedInUser;
import com.tushar.prmclient.dto.admin.UserResponse;
import com.tushar.prmclient.screen.admin.AdminDashboardScreen;
import com.tushar.prmclient.screen.employee.EmployeeDashboardScreen;

public final class PostLoginRouter {

    private static final String ADMIN_ROLE_NAME = "Admin";

    private PostLoginRouter() {
    }

    public static void routeToDashboard(AppContext context) {
        UserResponse userResponse = new AuthApiService(context).fetchCurrentUser();
        context.setCurrentUser(buildLoggedInUser(userResponse));

        if (ADMIN_ROLE_NAME.equals(userResponse.getRoles().get(0))) {
            new AdminDashboardScreen().show(context);
        } else {
            new EmployeeDashboardScreen().show(context);
        }
    }

    private static LoggedInUser buildLoggedInUser(UserResponse userResponse) {
        return new LoggedInUser(userResponse.getId(), userResponse.getFullName(), userResponse.getRoles().get(0));
    }
}
