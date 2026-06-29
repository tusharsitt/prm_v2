package com.tushar.prmclient.screen.admin;

import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.screen.AppScreen;

public class ManageProjectsScreen implements AppScreen {

    private static final String SCREEN_TITLE = "MANAGE PROJECTS";
    private static final String MENU_OPTION_LABEL = "Enter option";

    private static final int MENU_OPTION_CREATE_PROJECT = 1;
    private static final int MENU_OPTION_VIEW_ALL_PROJECTS = 2;
    private static final int MENU_OPTION_UPDATE_PROJECT_DETAILS = 3;
    private static final int MENU_OPTION_MANAGE_MILESTONES = 4;
    private static final int MENU_OPTION_BACK = 5;

    @Override
    public void show(AppContext context) {
        while (true) {
            context.getTerminal().clearScreen();
            displayMenu(context);
            int choice = context.getTerminal()
                    .promptChoice(MENU_OPTION_LABEL, MENU_OPTION_CREATE_PROJECT, MENU_OPTION_BACK);

            if (choice == MENU_OPTION_CREATE_PROJECT) {
                new CreateProjectScreen().show(context);
            } else if (choice == MENU_OPTION_VIEW_ALL_PROJECTS) {
                new ProjectListScreen().show(context);
            } else if (choice == MENU_OPTION_UPDATE_PROJECT_DETAILS) {
                new UpdateProjectDetailsScreen().show(context);
            } else if (choice == MENU_OPTION_MANAGE_MILESTONES) {
                new ManageMilestonesScreen().show(context);
            } else if (choice == MENU_OPTION_BACK) {
                return;
            }
        }
    }

    private void displayMenu(AppContext context) {
        context.getTerminal().boxHeader(SCREEN_TITLE);
        context.getTerminal().menuItem(MENU_OPTION_CREATE_PROJECT, "Create Project");
        context.getTerminal().menuItem(MENU_OPTION_VIEW_ALL_PROJECTS, "View All Projects");
        context.getTerminal().menuItem(MENU_OPTION_UPDATE_PROJECT_DETAILS, "Update Project Details");
        context.getTerminal().menuItem(MENU_OPTION_MANAGE_MILESTONES, "Manage Milestones");
        context.getTerminal().menuItem(MENU_OPTION_BACK, "Back");
    }
}
