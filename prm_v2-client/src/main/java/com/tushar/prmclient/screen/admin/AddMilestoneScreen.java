package com.tushar.prmclient.screen.admin;

import com.tushar.prmclient.api.ApiException;
import com.tushar.prmclient.api.project.ProjectApiService;
import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.dto.project.CreateMilestoneRequest;
import com.tushar.prmclient.screen.AppScreen;
import com.tushar.prmclient.util.InputValidator;

public class AddMilestoneScreen implements AppScreen {

    private static final String FIELD_REQUIRED_MESSAGE = "This field is required.";
    private static final String INVALID_DATE_MESSAGE = "Enter a valid date in yyyy-MM-dd format.";
    private static final String DUE_DATE_IN_PAST_MESSAGE = "Due date must be today or in the future.";
    private static final String INVALID_STORY_POINT_MESSAGE = "Enter a positive whole number.";
    private static final String TITLE_LABEL = "Milestone Title";
    private static final String DUE_DATE_LABEL = "Due Date (yyyy-MM-dd)";
    private static final String STORY_POINTS_LABEL = "Story Points";
    private static final String SUCCESS_MESSAGE = "Milestone added. ✓";

    private final Long projectId;

    public AddMilestoneScreen(Long projectId) {
        this.projectId = projectId;
    }

    @Override
    public void show(AppContext context) {
        context.getTerminal().clearScreen();

        String title = collectTitle(context);
        String dueDate = collectDueDate(context);
        Integer storyPoints = collectStoryPoints(context);

        submitNewMilestone(context, title, dueDate, storyPoints);
    }

    private String collectTitle(AppContext context) {
        while (true) {
            String title = context.getTerminal().prompt(TITLE_LABEL);
            if (InputValidator.isNonBlank(title)) {
                return title;
            }
            context.getTerminal().error(FIELD_REQUIRED_MESSAGE);
        }
    }

    private String collectDueDate(AppContext context) {
        while (true) {
            String dueDate = context.getTerminal().prompt(DUE_DATE_LABEL);
            if (!InputValidator.isNonBlank(dueDate)) {
                context.getTerminal().error(FIELD_REQUIRED_MESSAGE);
                continue;
            }
            if (!InputValidator.isValidIsoDate(dueDate)) {
                context.getTerminal().error(INVALID_DATE_MESSAGE);
                continue;
            }
            if (!InputValidator.isFutureOrPresentDate(dueDate)) {
                context.getTerminal().error(DUE_DATE_IN_PAST_MESSAGE);
                continue;
            }
            return dueDate;
        }
    }

    private Integer collectStoryPoints(AppContext context) {
        while (true) {
            String input = context.getTerminal().prompt(STORY_POINTS_LABEL);
            if (InputValidator.isPositiveInteger(input)) {
                return Integer.parseInt(input);
            }
            context.getTerminal().error(INVALID_STORY_POINT_MESSAGE);
        }
    }

    private void submitNewMilestone(AppContext context, String title, String dueDate, Integer storyPoints) {
        try {
            new ProjectApiService(context).addMilestone(
                    projectId, new CreateMilestoneRequest(title, dueDate, storyPoints));
            context.getTerminal().success(SUCCESS_MESSAGE);
        } catch (ApiException exception) {
            context.getTerminal().error(exception.getMessage());
        }
        context.getTerminal().pressEnterToContinue();
    }
}
