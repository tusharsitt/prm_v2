package com.tushar.prmclient.screen.admin;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import com.tushar.prmclient.api.ApiException;
import com.tushar.prmclient.api.project.ProjectApiService;
import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.dto.project.AllocationResponse;
import com.tushar.prmclient.screen.AppScreen;
import com.tushar.prmclient.util.InputValidator;

public class AllocationListScreen implements AppScreen {

    private static final String SCREEN_TITLE = "ALL ALLOCATIONS";
    private static final String TABLE_HEADER =
            "Employee             Project                       %      From          To";
    private static final String NO_END_DATE_PLACEHOLDER = "-";
    private static final String ACTIVE_ALLOCATIONS_LABEL = "Total Active Allocations: ";
    private static final String EMPLOYEE_NAME_FILTER_LABEL = "Filter by Employee Name (contains, blank = any)";
    private static final String PROJECT_NAME_FILTER_LABEL = "Filter by Project Name (contains, blank = any)";
    private static final String MENU_OPTION_LABEL = "Enter option";

    private static final int MENU_OPTION_FILTER = 1;
    private static final int MENU_OPTION_BACK = 2;

    @Override
    public void show(AppContext context) {
        List<AllocationResponse> allAllocations = fetchAllocations(context);
        if (allAllocations == null) {
            return;
        }

        List<AllocationResponse> currentView = allAllocations;
        while (true) {
            displayAllocations(context, currentView);
            int choice = promptMenuChoice(context);
            if (choice == MENU_OPTION_FILTER) {
                currentView = applyFilter(context, allAllocations);
            } else {
                return;
            }
        }
    }

    private List<AllocationResponse> fetchAllocations(AppContext context) {
        context.getTerminal().clearScreen();
        context.getTerminal().boxHeader(SCREEN_TITLE);
        try {
            return new ProjectApiService(context).getAllAllocations();
        } catch (ApiException exception) {
            context.getTerminal().error(exception.getMessage());
            context.getTerminal().pressEnterToContinue();
            return null;
        }
    }

    private void displayAllocations(AppContext context, List<AllocationResponse> allocations) {
        context.getTerminal().clearScreen();
        context.getTerminal().boxHeader(SCREEN_TITLE);
        context.getTerminal().println(TABLE_HEADER);
        context.getTerminal().divider();
        for (AllocationResponse allocation : allocations) {
            String endDate = allocation.getEndDate() != null ? allocation.getEndDate() : NO_END_DATE_PLACEHOLDER;
            context.getTerminal().println(String.format("%-20s %-28s %-6s %-13s %s",
                    allocation.getEmployeeName(), allocation.getProjectName(),
                    allocation.getBandwidthPercentage() + "%", allocation.getStartDate(), endDate));
        }
        context.getTerminal().divider();
        context.getTerminal().println(ACTIVE_ALLOCATIONS_LABEL + countActiveAllocations(allocations));
        context.getTerminal().menuItem(MENU_OPTION_FILTER, "Filter by Employee/Project");
        context.getTerminal().menuItem(MENU_OPTION_BACK, "Back");
    }

    private long countActiveAllocations(List<AllocationResponse> allocations) {
        LocalDate today = LocalDate.now();
        return allocations.stream()
                .filter(allocation -> allocation.getEndDate() == null
                        || !LocalDate.parse(allocation.getEndDate()).isBefore(today))
                .count();
    }

    private int promptMenuChoice(AppContext context) {
        return context.getTerminal().promptChoice(MENU_OPTION_LABEL, MENU_OPTION_FILTER, MENU_OPTION_BACK);
    }

    private List<AllocationResponse> applyFilter(AppContext context, List<AllocationResponse> allAllocations) {
        String employeeNameFilter = context.getTerminal().promptOptional(EMPLOYEE_NAME_FILTER_LABEL);
        String projectNameFilter = context.getTerminal().promptOptional(PROJECT_NAME_FILTER_LABEL);

        return allAllocations.stream()
                .filter(allocation -> matchesFilter(allocation.getEmployeeName(), employeeNameFilter))
                .filter(allocation -> matchesFilter(allocation.getProjectName(), projectNameFilter))
                .collect(Collectors.toList());
    }

    private boolean matchesFilter(String value, String filter) {
        return !InputValidator.isNonBlank(filter) || value.toLowerCase().contains(filter.toLowerCase());
    }
}
