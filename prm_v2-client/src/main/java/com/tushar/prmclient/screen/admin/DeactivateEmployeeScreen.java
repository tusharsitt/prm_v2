package com.tushar.prmclient.screen.admin;

import com.tushar.prmclient.api.ApiException;
import com.tushar.prmclient.api.admin.AdminApiService;
import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.screen.AppScreen;
import com.tushar.prmclient.util.InputValidator;

public class DeactivateEmployeeScreen implements AppScreen {

    private static final String SCREEN_TITLE = "DEACTIVATE EMPLOYEE";
    private static final String EMPLOYEE_ID_LABEL = "Enter Employee ID";
    private static final String INVALID_ID_MESSAGE = "Enter a valid positive numeric ID.";
    private static final String CONFIRM_LABEL = "Deactivate this employee? They will no longer be able to log in";
    private static final String SUCCESS_MESSAGE = "Employee deactivated. ✓";

    @Override
    public void show(AppContext context) {
        context.getTerminal().clearScreen();
        context.getTerminal().boxHeader(SCREEN_TITLE);

        Long employeeId = collectEmployeeId(context);
        if (!context.getTerminal().confirm(CONFIRM_LABEL)) {
            return;
        }

        deactivateEmployee(context, employeeId);
    }

    private Long collectEmployeeId(AppContext context) {
        while (true) {
            String input = context.getTerminal().prompt(EMPLOYEE_ID_LABEL);
            if (InputValidator.isPositiveLong(input)) {
                return Long.parseLong(input);
            }
            context.getTerminal().error(INVALID_ID_MESSAGE);
        }
    }

    private void deactivateEmployee(AppContext context, Long employeeId) {
        try {
            new AdminApiService(context).deactivateUser(employeeId);
            context.getTerminal().success(SUCCESS_MESSAGE);
        } catch (ApiException exception) {
            context.getTerminal().error(exception.getMessage());
        }
        context.getTerminal().pressEnterToContinue();
    }
}
