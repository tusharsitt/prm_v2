package com.tushar.prmclient.screen.admin;

import com.tushar.prmclient.api.auth.AuthApiService;
import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.screen.AppScreen;
import com.tushar.prmclient.screen.auth.LoginScreen;

public class AdminDashboardScreen implements AppScreen {

    private static final String SCREEN_TITLE = "ADMIN PANEL";
    private static final String MENU_OPTION_LABEL = "Enter option";
    private static final String NOT_IMPLEMENTED_MESSAGE = "This feature is not implemented yet.";

    private static final int MENU_OPTION_MANAGE_EMPLOYEES = 1;
    private static final int MENU_OPTION_MANAGE_PROJECTS = 2;
    private static final int MENU_OPTION_VIEW_ALLOCATIONS = 3;
    private static final int MENU_OPTION_MANAGE_USERS = 4;
    private static final int MENU_OPTION_SYSTEM_CONFIGURATION = 5;
    private static final int MENU_OPTION_LOGOUT = 6;

    @Override
    public void show(AppContext context) {
        while (true) {
            context.getTerminal().clearScreen();
            displayMenu(context);
            int choice = context.getTerminal()
                    .promptChoice(MENU_OPTION_LABEL, MENU_OPTION_MANAGE_EMPLOYEES, MENU_OPTION_LOGOUT);

            if (choice == MENU_OPTION_MANAGE_EMPLOYEES) {
                new ManageEmployeesScreen().show(context);
            } else if (choice == MENU_OPTION_MANAGE_PROJECTS) {
                new ManageProjectsScreen().show(context);
            } else if (choice == MENU_OPTION_VIEW_ALLOCATIONS) {
                new AllocationListScreen().show(context);
            } else if (choice == MENU_OPTION_MANAGE_USERS) {
                new ManageUsersScreen().show(context);
            } else if (choice == MENU_OPTION_LOGOUT) {
                handleLogout(context);
                return;
            } else {
                showNotImplemented(context);
            }
        }
    }

    private void displayMenu(AppContext context) {
        context.getTerminal().boxHeader(SCREEN_TITLE, "Welcome, " + context.getCurrentUser().getFullName());
        context.getTerminal().menuItem(MENU_OPTION_MANAGE_EMPLOYEES, "Manage Employees");
        context.getTerminal().menuItem(MENU_OPTION_MANAGE_PROJECTS, "Manage Projects");
        context.getTerminal().menuItem(MENU_OPTION_VIEW_ALLOCATIONS, "View All Allocations");
        context.getTerminal().menuItem(MENU_OPTION_MANAGE_USERS, "Manage Users");
        context.getTerminal().menuItem(MENU_OPTION_SYSTEM_CONFIGURATION, "System Configuration");
        context.getTerminal().menuItem(MENU_OPTION_LOGOUT, "Logout");
    }

    private void showNotImplemented(AppContext context) {
        context.getTerminal().info(NOT_IMPLEMENTED_MESSAGE);
        context.getTerminal().pressEnterToContinue();
    }

    private void handleLogout(AppContext context) {
        new AuthApiService(context).logout();
        new LoginScreen().show(context);
    }
}
