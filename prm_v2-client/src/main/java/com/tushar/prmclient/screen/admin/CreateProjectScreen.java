package com.tushar.prmclient.screen.admin;

import com.tushar.prmclient.api.ApiException;
import com.tushar.prmclient.api.project.ProjectApiService;
import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.dto.project.CreateProjectRequest;
import com.tushar.prmclient.dto.project.ProjectStatus;
import com.tushar.prmclient.screen.AppScreen;
import com.tushar.prmclient.util.InputValidator;

public class CreateProjectScreen implements AppScreen {

    private static final String SCREEN_TITLE = "CREATE PROJECT";
    private static final String SUCCESS_MESSAGE = "Project created. ✓";
    private static final String FIELD_REQUIRED_MESSAGE = "This field is required.";
    private static final String INVALID_DATE_MESSAGE = "Enter a valid date in yyyy-MM-dd format.";
    private static final String END_DATE_BEFORE_START_MESSAGE = "End date must be after the start date.";
    private static final String INVALID_MANAGER_ID_MESSAGE = "Enter a valid positive numeric Manager ID.";
    private static final String NAME_LABEL = "Project Name";
    private static final String DESCRIPTION_LABEL = "Description";
    private static final String START_DATE_LABEL = "Start Date (yyyy-MM-dd)";
    private static final String END_DATE_LABEL = "End Date (yyyy-MM-dd)";
    private static final String STATUS_LABEL = "Status";
    private static final String MANAGER_ID_LABEL = "Assign Manager (Enter Manager ID)";

    private static final ProjectStatus[] CREATE_STATUS_OPTIONS = { ProjectStatus.Planned, ProjectStatus.Active,
            ProjectStatus.OnHold };

    @Override
    public void show(AppContext context) {
        context.getTerminal().clearScreen();
        context.getTerminal().boxHeader(SCREEN_TITLE);

        String name = collectName(context);
        String description = context.getTerminal().promptOptional(DESCRIPTION_LABEL);
        String startDate = collectStartDate(context);
        String endDate = collectEndDate(context, startDate);
        ProjectStatus status = collectStatus(context);
        Long managerId = collectManagerId(context);

        submitNewProject(context, name, description, startDate, endDate, status, managerId);
    }

    private String collectName(AppContext context) {
        while (true) {
            String name = context.getTerminal().prompt(NAME_LABEL);
            if (InputValidator.isNonBlank(name)) {
                return name;
            }
            context.getTerminal().error(FIELD_REQUIRED_MESSAGE);
        }
    }

    private String collectStartDate(AppContext context) {
        while (true) {
            String startDate = context.getTerminal().prompt(START_DATE_LABEL);
            if (!InputValidator.isNonBlank(startDate)) {
                context.getTerminal().error(FIELD_REQUIRED_MESSAGE);
                continue;
            }
            if (!InputValidator.isValidIsoDate(startDate)) {
                context.getTerminal().error(INVALID_DATE_MESSAGE);
                continue;
            }
            return startDate;
        }
    }

    private String collectEndDate(AppContext context, String startDate) {
        while (true) {
            String endDate = context.getTerminal().promptOptional(END_DATE_LABEL);
            if (!InputValidator.isNonBlank(endDate)) {
                return null;
            }
            if (!InputValidator.isValidIsoDate(endDate)) {
                context.getTerminal().error(INVALID_DATE_MESSAGE);
                continue;
            }
            if (!InputValidator.isDateAfter(endDate, startDate)) {
                context.getTerminal().error(END_DATE_BEFORE_START_MESSAGE);
                continue;
            }
            return endDate;
        }
    }

    private ProjectStatus collectStatus(AppContext context) {
        for (int index = 0; index < CREATE_STATUS_OPTIONS.length; index++) {
            context.getTerminal().menuItem(index + 1, CREATE_STATUS_OPTIONS[index].name());
        }
        int selection = context.getTerminal().promptChoice(STATUS_LABEL, 1, CREATE_STATUS_OPTIONS.length);
        return CREATE_STATUS_OPTIONS[selection - 1];
    }

    private Long collectManagerId(AppContext context) {
        while (true) {
            String input = context.getTerminal().prompt(MANAGER_ID_LABEL);
            if (InputValidator.isPositiveLong(input)) {
                return Long.parseLong(input);
            }
            context.getTerminal().error(INVALID_MANAGER_ID_MESSAGE);
        }
    }

    private void submitNewProject(AppContext context, String name, String description, String startDate,
            String endDate, ProjectStatus status, Long managerId) {
        try {
            new ProjectApiService(context).createProject(
                    new CreateProjectRequest(name, description, startDate, endDate, status, managerId));
            context.getTerminal().success(SUCCESS_MESSAGE);
        } catch (ApiException exception) {
            context.getTerminal().error(exception.getMessage());
        }
        context.getTerminal().pressEnterToContinue();
    }
}
