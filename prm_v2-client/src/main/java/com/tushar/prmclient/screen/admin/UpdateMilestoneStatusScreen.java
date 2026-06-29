package com.tushar.prmclient.screen.admin;

import java.util.List;

import com.tushar.prmclient.api.ApiException;
import com.tushar.prmclient.api.project.ProjectApiService;
import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.dto.project.MilestoneResponse;
import com.tushar.prmclient.dto.project.MilestoneStatus;
import com.tushar.prmclient.dto.project.UpdateMilestoneStatusRequest;
import com.tushar.prmclient.screen.AppScreen;

public class UpdateMilestoneStatusScreen implements AppScreen {

    private static final String MILESTONE_PROMPT_LABEL = "Milestone #";
    private static final String NEW_STATUS_LABEL = "New Status";
    private static final String NO_MILESTONES_MESSAGE = "This project has no milestones yet.";
    private static final String SUCCESS_MESSAGE = "Milestone updated. ✓";

    private final List<MilestoneResponse> currentMilestones;

    public UpdateMilestoneStatusScreen(List<MilestoneResponse> currentMilestones) {
        this.currentMilestones = currentMilestones;
    }

    @Override
    public void show(AppContext context) {
        context.getTerminal().clearScreen();

        if (currentMilestones.isEmpty()) {
            context.getTerminal().info(NO_MILESTONES_MESSAGE);
            context.getTerminal().pressEnterToContinue();
            return;
        }

        Long milestoneId = collectMilestoneSelection(context);
        MilestoneStatus status = collectStatusSelection(context);

        submitUpdate(context, milestoneId, status);
    }

    private Long collectMilestoneSelection(AppContext context) {
        for (int index = 0; index < currentMilestones.size(); index++) {
            MilestoneResponse milestone = currentMilestones.get(index);
            context.getTerminal().menuItem(index + 1, milestone.getName() + "  (" + milestone.getStatus() + ")");
        }
        int selection = context.getTerminal().promptChoice(MILESTONE_PROMPT_LABEL, 1, currentMilestones.size());
        return currentMilestones.get(selection - 1).getId();
    }

    private MilestoneStatus collectStatusSelection(AppContext context) {
        MilestoneStatus[] statusOptions = MilestoneStatus.values();
        for (int index = 0; index < statusOptions.length; index++) {
            context.getTerminal().menuItem(index + 1, statusOptions[index].name());
        }
        int selection = context.getTerminal().promptChoice(NEW_STATUS_LABEL, 1, statusOptions.length);
        return statusOptions[selection - 1];
    }

    private void submitUpdate(AppContext context, Long milestoneId, MilestoneStatus status) {
        try {
            new ProjectApiService(context).updateMilestoneStatus(
                    milestoneId, new UpdateMilestoneStatusRequest(status));
            context.getTerminal().success(SUCCESS_MESSAGE);
        } catch (ApiException exception) {
            context.getTerminal().error(exception.getMessage());
        }
        context.getTerminal().pressEnterToContinue();
    }
}
