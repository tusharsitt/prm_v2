package com.tushar.prmclient.screen.admin;

import java.util.List;

import com.tushar.prmclient.api.ApiException;
import com.tushar.prmclient.api.employee.EmployeeApiService;
import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.dto.employee.EmployeeResponse;
import com.tushar.prmclient.dto.employee.EmployeeStatus;
import com.tushar.prmclient.screen.AppScreen;

public class EmployeeListScreen implements AppScreen {

    private static final String SCREEN_TITLE = "ALL EMPLOYEES";
    private static final String TABLE_HEADER = "ID    Name                          Department          Status";

    @Override
    public void show(AppContext context) {
        context.getTerminal().clearScreen();
        context.getTerminal().boxHeader(SCREEN_TITLE);

        List<EmployeeResponse> employees = fetchEmployees(context);
        if (employees == null) {
            return;
        }

        displayEmployees(context, employees);
        displaySummary(context, employees);
        context.getTerminal().pressEnterToContinue();
    }

    private List<EmployeeResponse> fetchEmployees(AppContext context) {
        try {
            return new EmployeeApiService(context).getAllEmployees();
        } catch (ApiException exception) {
            context.getTerminal().error(exception.getMessage());
            context.getTerminal().pressEnterToContinue();
            return null;
        }
    }

    private void displayEmployees(AppContext context, List<EmployeeResponse> employees) {
        context.getTerminal().println(TABLE_HEADER);
        context.getTerminal().divider();
        for (EmployeeResponse employee : employees) {
            context.getTerminal().println(String.format("%-6s%-30s%-20s%s",
                    employee.getEmployeeId(), employee.getFullName(), employee.getDepartment(),
                    employee.getStatus()));
        }
        context.getTerminal().divider();
    }

    private void displaySummary(AppContext context, List<EmployeeResponse> employees) {
        long allocatedCount = employees.stream()
                .filter(employee -> employee.getStatus() == EmployeeStatus.Allocated)
                .count();
        long benchCount = employees.size() - allocatedCount;
        context.getTerminal().println(
                "Total: " + employees.size() + "   |   Allocated: " + allocatedCount + "   |   Bench: " + benchCount);
    }
}
