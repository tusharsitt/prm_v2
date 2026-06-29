package com.tushar.prmclient.screen.employee;

import com.tushar.prmclient.api.auth.AuthApiService;
import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.screen.AppScreen;
import com.tushar.prmclient.screen.auth.LoginScreen;

public class EmployeeDashboardScreen implements AppScreen {

    private static final String SCREEN_TITLE = "EMPLOYEE PANEL";
    private static final String PLACEHOLDER_NOTICE = "Manager/Employee dashboards are not yet implemented.";
    private static final String MENU_OPTION_LABEL = "Enter option";
    private static final int MENU_OPTION_LOGOUT = 1;

    @Override
    public void show(AppContext context) {
        while (true) {
            context.getTerminal().clearScreen();
            context.getTerminal().boxHeader(SCREEN_TITLE, "Welcome, " + context.getCurrentUser().getFullName());
            context.getTerminal().info(PLACEHOLDER_NOTICE);
            context.getTerminal().menuItem(MENU_OPTION_LOGOUT, "Logout");

            int choice = context.getTerminal().promptChoice(MENU_OPTION_LABEL, MENU_OPTION_LOGOUT, MENU_OPTION_LOGOUT);
            if (choice == MENU_OPTION_LOGOUT) {
                handleLogout(context);
                return;
            }
        }
    }

    private void handleLogout(AppContext context) {
        new AuthApiService(context).logout();
        new LoginScreen().show(context);
    }
}
