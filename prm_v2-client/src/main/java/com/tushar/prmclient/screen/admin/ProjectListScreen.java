package com.tushar.prmclient.screen.admin;

import java.util.List;

import com.tushar.prmclient.api.ApiException;
import com.tushar.prmclient.api.project.ProjectApiService;
import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.dto.project.ProjectResponse;
import com.tushar.prmclient.screen.AppScreen;

public class ProjectListScreen implements AppScreen {

    private static final String SCREEN_TITLE = "ALL PROJECTS";
    private static final String TABLE_HEADER = "ID    Name                          Manager             End Date      Status      SP Done/Total";
    private static final String NO_END_DATE_PLACEHOLDER = "-";

    @Override
    public void show(AppContext context) {
        context.getTerminal().clearScreen();
        context.getTerminal().boxHeader(SCREEN_TITLE);

        List<ProjectResponse> projects = fetchProjects(context);
        if (projects == null) {
            return;
        }

        displayProjects(context, projects);
        context.getTerminal().pressEnterToContinue();
    }

    private List<ProjectResponse> fetchProjects(AppContext context) {
        try {
            return new ProjectApiService(context).getAllProjects();
        } catch (ApiException exception) {
            context.getTerminal().error(exception.getMessage());
            context.getTerminal().pressEnterToContinue();
            return null;
        }
    }

    private void displayProjects(AppContext context, List<ProjectResponse> projects) {
        context.getTerminal().println(TABLE_HEADER);
        context.getTerminal().divider();
        for (ProjectResponse project : projects) {
            String endDate = project.getEndDate() != null ? project.getEndDate() : NO_END_DATE_PLACEHOLDER;
            String storyPointsSummary = project.getCompletedStoryPoints() + " / " + project.getTotalStoryPoints();
            context.getTerminal().println(String.format("%-6s%-30s%-20s%-14s%-12s%s",
                    project.getId(), project.getName(), project.getManagerName(), endDate, project.getStatus(),
                    storyPointsSummary));
        }
        context.getTerminal().divider();
    }
}
