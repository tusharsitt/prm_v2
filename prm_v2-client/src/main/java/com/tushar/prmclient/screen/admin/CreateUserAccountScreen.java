package com.tushar.prmclient.screen.admin;

import java.util.List;

import com.tushar.prmclient.api.ApiException;
import com.tushar.prmclient.api.admin.AdminApiService;
import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.dto.admin.Department;
import com.tushar.prmclient.dto.admin.RegisterRequest;
import com.tushar.prmclient.dto.admin.RoleResponse;
import com.tushar.prmclient.screen.AppScreen;
import com.tushar.prmclient.util.InputValidator;

public class CreateUserAccountScreen implements AppScreen {

    private static final String SCREEN_TITLE = "CREATE USER ACCOUNT";
    private static final String SUCCESS_MESSAGE = "Account created. User must change password on first login. ✓";
    private static final String FIELD_REQUIRED_MESSAGE = "This field is required.";
    private static final String INVALID_EMAIL_MESSAGE = "Enter a valid email address.";
    private static final String WEAK_PASSWORD_MESSAGE =
            "Password must be at least 8 characters, with one uppercase letter and one number.";
    private static final String ROLE_PROMPT_LABEL = "Role";
    private static final String DEPARTMENT_PROMPT_LABEL = "Department";

    @Override
    public void show(AppContext context) {
        context.getTerminal().clearScreen();
        context.getTerminal().boxHeader(SCREEN_TITLE);

        List<RoleResponse> roles = fetchAvailableRoles(context);
        if (roles == null || roles.isEmpty()) {
            return;
        }

        String fullName = collectFullName(context);
        String email = collectEmail(context);
        String username = collectUsername(context);
        String temporaryPassword = collectTemporaryPassword(context);
        Long roleId = collectRoleSelection(context, roles);
        Department department = collectDepartmentSelection(context);

        submitNewUser(context, fullName, email, username, temporaryPassword, roleId, department);
    }

    private List<RoleResponse> fetchAvailableRoles(AppContext context) {
        try {
            return new AdminApiService(context).getAllRoles();
        } catch (ApiException exception) {
            context.getTerminal().error(exception.getMessage());
            context.getTerminal().pressEnterToContinue();
            return null;
        }
    }

    private String collectFullName(AppContext context) {
        while (true) {
            String fullName = context.getTerminal().prompt("Full Name");
            if (InputValidator.isNonBlank(fullName)) {
                return fullName;
            }
            context.getTerminal().error(FIELD_REQUIRED_MESSAGE);
        }
    }

    private String collectEmail(AppContext context) {
        while (true) {
            String email = context.getTerminal().prompt("Email");
            if (!InputValidator.isNonBlank(email)) {
                context.getTerminal().error(FIELD_REQUIRED_MESSAGE);
                continue;
            }
            if (!InputValidator.isValidEmail(email)) {
                context.getTerminal().error(INVALID_EMAIL_MESSAGE);
                continue;
            }
            return email;
        }
    }

    private String collectUsername(AppContext context) {
        while (true) {
            String username = context.getTerminal().prompt("Username");
            if (InputValidator.isNonBlank(username)) {
                return username;
            }
            context.getTerminal().error(FIELD_REQUIRED_MESSAGE);
        }
    }

    private String collectTemporaryPassword(AppContext context) {
        while (true) {
            String temporaryPassword = context.getTerminal().promptPassword("Temporary Password");
            if (!InputValidator.isNonBlank(temporaryPassword)) {
                context.getTerminal().error(FIELD_REQUIRED_MESSAGE);
                continue;
            }
            if (!InputValidator.isStrongPassword(temporaryPassword)) {
                context.getTerminal().error(WEAK_PASSWORD_MESSAGE);
                continue;
            }
            return temporaryPassword;
        }
    }

    private Long collectRoleSelection(AppContext context, List<RoleResponse> roles) {
        for (int index = 0; index < roles.size(); index++) {
            context.getTerminal().menuItem(index + 1, roles.get(index).getName());
        }
        int selection = context.getTerminal().promptChoice(ROLE_PROMPT_LABEL, 1, roles.size());
        return roles.get(selection - 1).getId();
    }

    private Department collectDepartmentSelection(AppContext context) {
        Department[] departments = Department.values();
        for (int index = 0; index < departments.length; index++) {
            context.getTerminal().menuItem(index + 1, departments[index].name());
        }
        int selection = context.getTerminal().promptChoice(DEPARTMENT_PROMPT_LABEL, 1, departments.length);
        return departments[selection - 1];
    }

    private void submitNewUser(AppContext context, String fullName, String email, String username,
                                String temporaryPassword, Long roleId, Department department) {
        try {
            new AdminApiService(context).createUser(
                    new RegisterRequest(fullName, email, username, temporaryPassword, roleId, department));
            context.getTerminal().success(SUCCESS_MESSAGE);
        } catch (ApiException exception) {
            context.getTerminal().error(exception.getMessage());
        }
        context.getTerminal().pressEnterToContinue();
    }
}
