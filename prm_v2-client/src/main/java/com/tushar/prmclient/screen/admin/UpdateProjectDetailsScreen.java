package com.tushar.prmclient.screen.admin;

import com.tushar.prmclient.api.ApiException;
import com.tushar.prmclient.api.project.ProjectApiService;
import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.dto.project.ProjectResponse;
import com.tushar.prmclient.dto.project.ProjectStatus;
import com.tushar.prmclient.dto.project.UpdateProjectRequest;
import com.tushar.prmclient.screen.AppScreen;
import com.tushar.prmclient.util.InputValidator;

public class UpdateProjectDetailsScreen implements AppScreen {

    private static final String SCREEN_TITLE = "UPDATE PROJECT DETAILS";
    private static final String PROJECT_ID_LABEL = "Enter Project ID";
    private static final String INVALID_PROJECT_ID_MESSAGE = "Enter a valid positive numeric Project ID.";
    private static final String NAME_LABEL_FORMAT = "Project Name [%s]";
    private static final String DESCRIPTION_LABEL_FORMAT = "Description [%s]";
    private static final String START_DATE_LABEL_FORMAT = "Start Date (yyyy-MM-dd) [%s]";
    private static final String END_DATE_LABEL_FORMAT = "End Date (yyyy-MM-dd) [%s]";
    private static final String STATUS_LABEL = "Status";
    private static final String MANAGER_ID_LABEL_FORMAT = "Assign Manager (Enter Manager ID) [%s]";
    private static final String NO_END_DATE_PLACEHOLDER = "none";
    private static final String KEEP_CURRENT_OPTION_FORMAT = "Keep current (%s)";
    private static final String INVALID_DATE_MESSAGE = "Enter a valid date in yyyy-MM-dd format, or leave blank.";
    private static final String END_DATE_BEFORE_START_MESSAGE = "End date must be after the start date.";
    private static final String INVALID_MANAGER_ID_MESSAGE =
            "Enter a valid positive numeric Manager ID, or leave blank.";
    private static final String STORY_POINTS_SUMMARY_FORMAT = "Story Points: %d / %d (completed/total)";
    private static final String SUCCESS_MESSAGE = "Project updated. ✓";

    @Override
    public void show(AppContext context) {
        context.getTerminal().clearScreen();
        context.getTerminal().boxHeader(SCREEN_TITLE);

        Long projectId = collectProjectId(context);
        ProjectResponse currentProject = fetchProject(context, projectId);
        if (currentProject == null) {
            return;
        }

        context.getTerminal().println("-- " + currentProject.getName() + " --");

        String name = collectName(context, currentProject);
        String description = collectDescription(context, currentProject);
        String startDate = collectStartDate(context, currentProject);
        String endDate = collectEndDate(context, currentProject, startDate);
        ProjectStatus status = collectStatus(context, currentProject);
        Long managerId = collectManagerId(context, currentProject);

        displayStoryPointsSummary(context, currentProject);
        submitUpdate(context, projectId, name, description, startDate, endDate, status, managerId);
    }

    private Long collectProjectId(AppContext context) {
        while (true) {
            String input = context.getTerminal().prompt(PROJECT_ID_LABEL);
            if (InputValidator.isPositiveLong(input)) {
                return Long.parseLong(input);
            }
            context.getTerminal().error(INVALID_PROJECT_ID_MESSAGE);
        }
    }

    private ProjectResponse fetchProject(AppContext context, Long projectId) {
        try {
            return new ProjectApiService(context).getProjectById(projectId);
        } catch (ApiException exception) {
            context.getTerminal().error(exception.getMessage());
            context.getTerminal().pressEnterToContinue();
            return null;
        }
    }

    private String collectName(AppContext context, ProjectResponse currentProject) {
        String label = String.format(NAME_LABEL_FORMAT, currentProject.getName());
        String input = context.getTerminal().promptOptional(label);
        return InputValidator.isNonBlank(input) ? input : currentProject.getName();
    }

    private String collectDescription(AppContext context, ProjectResponse currentProject) {
        String currentDescription = currentProject.getDescription() != null ? currentProject.getDescription() : "";
        String label = String.format(DESCRIPTION_LABEL_FORMAT, currentDescription);
        String input = context.getTerminal().promptOptional(label);
        return InputValidator.isNonBlank(input) ? input : currentProject.getDescription();
    }

    private String collectStartDate(AppContext context, ProjectResponse currentProject) {
        String label = String.format(START_DATE_LABEL_FORMAT, currentProject.getStartDate());
        while (true) {
            String input = context.getTerminal().promptOptional(label);
            if (!InputValidator.isNonBlank(input)) {
                return currentProject.getStartDate();
            }
            if (!InputValidator.isValidIsoDate(input)) {
                context.getTerminal().error(INVALID_DATE_MESSAGE);
                continue;
            }
            return input;
        }
    }

    private String collectEndDate(AppContext context, ProjectResponse currentProject, String resolvedStartDate) {
        String currentEndDate =
                currentProject.getEndDate() != null ? currentProject.getEndDate() : NO_END_DATE_PLACEHOLDER;
        String label = String.format(END_DATE_LABEL_FORMAT, currentEndDate);
        while (true) {
            String input = context.getTerminal().promptOptional(label);
            if (!InputValidator.isNonBlank(input)) {
                return currentProject.getEndDate();
            }
            if (!InputValidator.isValidIsoDate(input)) {
                context.getTerminal().error(INVALID_DATE_MESSAGE);
                continue;
            }
            if (!InputValidator.isDateAfter(input, resolvedStartDate)) {
                context.getTerminal().error(END_DATE_BEFORE_START_MESSAGE);
                continue;
            }
            return input;
        }
    }

    private ProjectStatus collectStatus(AppContext context, ProjectResponse currentProject) {
        ProjectStatus[] statusOptions = ProjectStatus.values();
        context.getTerminal().menuItem(0, String.format(KEEP_CURRENT_OPTION_FORMAT, currentProject.getStatus()));
        for (int index = 0; index < statusOptions.length; index++) {
            context.getTerminal().menuItem(index + 1, statusOptions[index].name());
        }
        int selection = context.getTerminal().promptChoice(STATUS_LABEL, 0, statusOptions.length);
        return selection == 0 ? currentProject.getStatus() : statusOptions[selection - 1];
    }

    private Long collectManagerId(AppContext context, ProjectResponse currentProject) {
        String label = String.format(MANAGER_ID_LABEL_FORMAT, currentProject.getManagerId());
        while (true) {
            String input = context.getTerminal().promptOptional(label);
            if (!InputValidator.isNonBlank(input)) {
                return currentProject.getManagerId();
            }
            if (!InputValidator.isPositiveLong(input)) {
                context.getTerminal().error(INVALID_MANAGER_ID_MESSAGE);
                continue;
            }
            return Long.parseLong(input);
        }
    }

    private void displayStoryPointsSummary(AppContext context, ProjectResponse currentProject) {
        context.getTerminal().info(String.format(STORY_POINTS_SUMMARY_FORMAT,
                currentProject.getCompletedStoryPoints(), currentProject.getTotalStoryPoints()));
    }

    private void submitUpdate(AppContext context, Long projectId, String name, String description,
                               String startDate, String endDate, ProjectStatus status, Long managerId) {
        try {
            new ProjectApiService(context).updateProject(projectId,
                    new UpdateProjectRequest(name, description, startDate, endDate, status, managerId));
            context.getTerminal().success(SUCCESS_MESSAGE);
        } catch (ApiException exception) {
            context.getTerminal().error(exception.getMessage());
        }
        context.getTerminal().pressEnterToContinue();
    }
}
