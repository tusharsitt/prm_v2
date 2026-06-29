package com.tushar.prmclient.screen.admin;

import com.tushar.prmclient.api.ApiException;
import com.tushar.prmclient.api.employee.EmployeeApiService;
import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.screen.AppScreen;
import com.tushar.prmclient.util.InputValidator;

public class AssignManagerScreen implements AppScreen {

    private static final String SCREEN_TITLE = "ASSIGN MANAGER";
    private static final String EMPLOYEE_USER_ID_LABEL = "Employee User ID";
    private static final String MANAGER_USER_ID_LABEL = "Manager User ID";
    private static final String INVALID_ID_MESSAGE = "Enter a valid positive numeric ID.";
    private static final String SUCCESS_MESSAGE = "Manager assigned. ✓";

    @Override
    public void show(AppContext context) {
        context.getTerminal().clearScreen();
        context.getTerminal().boxHeader(SCREEN_TITLE);

        Long employeeId = collectId(context, EMPLOYEE_USER_ID_LABEL);
        Long managerId = collectId(context, MANAGER_USER_ID_LABEL);

        assignManager(context, employeeId, managerId);
    }

    private Long collectId(AppContext context, String label) {
        while (true) {
            String input = context.getTerminal().prompt(label);
            if (InputValidator.isPositiveLong(input)) {
                return Long.parseLong(input);
            }
            context.getTerminal().error(INVALID_ID_MESSAGE);
        }
    }

    private void assignManager(AppContext context, Long employeeId, Long managerId) {
        try {
            new EmployeeApiService(context).assignManager(employeeId, managerId);
            context.getTerminal().success(SUCCESS_MESSAGE);
        } catch (ApiException exception) {
            context.getTerminal().error(exception.getMessage());
        }
        context.getTerminal().pressEnterToContinue();
    }
}
