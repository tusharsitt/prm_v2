package com.tushar.prmclient.screen.admin;

import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.screen.AppScreen;

public class ManageUsersScreen implements AppScreen {

    private static final String SCREEN_TITLE = "MANAGE USERS";
    private static final String MENU_OPTION_LABEL = "Enter option";
    private static final String NOT_IMPLEMENTED_MESSAGE = "This feature is not implemented yet.";

    private static final int MENU_OPTION_CREATE_USER_ACCOUNT = 1;
    private static final int MENU_OPTION_VIEW_ALL_USERS = 2;
    private static final int MENU_OPTION_RESET_USER_PASSWORD = 3;
    private static final int MENU_OPTION_DEACTIVATE_USER = 4;
    private static final int MENU_OPTION_BACK = 5;

    @Override
    public void show(AppContext context) {
        while (true) {
            context.getTerminal().clearScreen();
            displayMenu(context);
            int choice = context.getTerminal()
                    .promptChoice(MENU_OPTION_LABEL, MENU_OPTION_CREATE_USER_ACCOUNT, MENU_OPTION_BACK);

            if (choice == MENU_OPTION_CREATE_USER_ACCOUNT) {
                new CreateUserAccountScreen().show(context);
            } else if (choice == MENU_OPTION_BACK) {
                return;
            } else {
                showNotImplemented(context);
            }
        }
    }

    private void displayMenu(AppContext context) {
        context.getTerminal().boxHeader(SCREEN_TITLE);
        context.getTerminal().menuItem(MENU_OPTION_CREATE_USER_ACCOUNT, "Create User Account");
        context.getTerminal().menuItem(MENU_OPTION_VIEW_ALL_USERS, "View All Users");
        context.getTerminal().menuItem(MENU_OPTION_RESET_USER_PASSWORD, "Reset User Password");
        context.getTerminal().menuItem(MENU_OPTION_DEACTIVATE_USER, "Deactivate User");
        context.getTerminal().menuItem(MENU_OPTION_BACK, "Back");
    }

    private void showNotImplemented(AppContext context) {
        context.getTerminal().info(NOT_IMPLEMENTED_MESSAGE);
        context.getTerminal().pressEnterToContinue();
    }
}
