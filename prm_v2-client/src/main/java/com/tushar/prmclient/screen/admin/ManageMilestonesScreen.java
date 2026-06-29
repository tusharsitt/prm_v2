package com.tushar.prmclient.screen.admin;

import java.util.List;

import com.tushar.prmclient.api.ApiException;
import com.tushar.prmclient.api.project.ProjectApiService;
import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.dto.project.MilestoneResponse;
import com.tushar.prmclient.dto.project.ProjectResponse;
import com.tushar.prmclient.screen.AppScreen;
import com.tushar.prmclient.util.InputValidator;

public class ManageMilestonesScreen implements AppScreen {

    private static final String SCREEN_TITLE = "MILESTONES";
    private static final String PROJECT_ID_LABEL = "Enter Project ID";
    private static final String INVALID_PROJECT_ID_MESSAGE = "Enter a valid positive numeric Project ID.";
    private static final String TABLE_HEADER = "#    Title                         Due Date      Story Pts   Status";
    private static final String NO_MILESTONES_MESSAGE = "  (no milestones yet)";
    private static final String STORY_POINTS_SUMMARY_FORMAT = "Total: %d SP   |   Completed: %d SP";
    private static final String MENU_OPTION_LABEL = "Enter option";

    private static final int MENU_OPTION_ADD_MILESTONE = 1;
    private static final int MENU_OPTION_UPDATE_MILESTONE_STATUS = 2;
    private static final int MENU_OPTION_BACK = 3;

    @Override
    public void show(AppContext context) {
        context.getTerminal().clearScreen();
        context.getTerminal().boxHeader(SCREEN_TITLE);
        Long projectId = collectProjectId(context);

        while (true) {
            context.getTerminal().clearScreen();
            context.getTerminal().boxHeader(SCREEN_TITLE);

            ProjectResponse project = fetchProject(context, projectId);
            if (project == null) {
                return;
            }
            context.getTerminal().println("-- " + project.getName() + " --");

            List<MilestoneResponse> milestones = fetchMilestones(context, projectId);
            if (milestones == null) {
                return;
            }
            displayMilestones(context, milestones);
            displayStoryPointsSummary(context, project);

            displayMenu(context);
            int choice = context.getTerminal()
                    .promptChoice(MENU_OPTION_LABEL, MENU_OPTION_ADD_MILESTONE, MENU_OPTION_BACK);

            if (choice == MENU_OPTION_ADD_MILESTONE) {
                new AddMilestoneScreen(projectId).show(context);
            } else if (choice == MENU_OPTION_UPDATE_MILESTONE_STATUS) {
                new UpdateMilestoneStatusScreen(milestones).show(context);
            } else {
                return;
            }
        }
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

    private List<MilestoneResponse> fetchMilestones(AppContext context, Long projectId) {
        try {
            return new ProjectApiService(context).getMilestonesForProject(projectId);
        } catch (ApiException exception) {
            context.getTerminal().error(exception.getMessage());
            context.getTerminal().pressEnterToContinue();
            return null;
        }
    }

    private void displayMilestones(AppContext context, List<MilestoneResponse> milestones) {
        context.getTerminal().println(TABLE_HEADER);
        context.getTerminal().divider();
        if (milestones.isEmpty()) {
            context.getTerminal().println(NO_MILESTONES_MESSAGE);
        }
        for (int index = 0; index < milestones.size(); index++) {
            MilestoneResponse milestone = milestones.get(index);
            context.getTerminal().println(String.format("%-5s%-30s%-14s%-12s%s",
                    (index + 1) + ".", milestone.getName(), milestone.getDueDate(), milestone.getStoryPoint(),
                    milestone.getStatus()));
        }
        context.getTerminal().divider();
    }

    private void displayStoryPointsSummary(AppContext context, ProjectResponse project) {
        context.getTerminal().println(String.format(STORY_POINTS_SUMMARY_FORMAT,
                project.getTotalStoryPoints(), project.getCompletedStoryPoints()));
    }

    private void displayMenu(AppContext context) {
        context.getTerminal().menuItem(MENU_OPTION_ADD_MILESTONE, "Add Milestone");
        context.getTerminal().menuItem(MENU_OPTION_UPDATE_MILESTONE_STATUS, "Update Milestone Status");
        context.getTerminal().menuItem(MENU_OPTION_BACK, "Back");
    }
}
