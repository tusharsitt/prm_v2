package com.tushar.prmclient.screen.auth;

import com.tushar.prmclient.api.ApiException;
import com.tushar.prmclient.api.auth.AuthApiService;
import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.dto.auth.AuthResponse;
import com.tushar.prmclient.screen.AppScreen;

public class LoginScreen implements AppScreen {

    private static final String APP_TITLE = "PROJECT & RESOURCE MANAGEMENT TOOL";
    private static final String APP_SUBTITLE = "Learn & Code — Final Project";
    private static final String MENU_OPTION_LABEL = "Enter option";
    private static final String GOODBYE_MESSAGE = "Goodbye!";

    private static final int MENU_OPTION_LOGIN = 1;
    private static final int MENU_OPTION_EXIT = 2;

    @Override
    public void show(AppContext context) {
        while (true) {
            context.getTerminal().clearScreen();
            displayMenu(context);
            int choice = context.getTerminal().promptChoice(MENU_OPTION_LABEL, MENU_OPTION_LOGIN, MENU_OPTION_EXIT);

            if (choice == MENU_OPTION_EXIT) {
                handleExit(context);
                return;
            }

            if (attemptLogin(context)) {
                return;
            }
        }
    }

    private void displayMenu(AppContext context) {
        context.getTerminal().boxHeader(APP_TITLE, APP_SUBTITLE);
        context.getTerminal().menuItem(MENU_OPTION_LOGIN, "Login");
        context.getTerminal().menuItem(MENU_OPTION_EXIT, "Exit");
    }

    private void handleExit(AppContext context) {
        context.getTerminal().println(GOODBYE_MESSAGE);
        System.exit(0);
    }

    private boolean attemptLogin(AppContext context) {
        String username = collectUsername(context);
        String password = collectPassword(context);

        try {
            AuthResponse authResponse = authenticate(context, username, password);
            handlePostLoginRedirect(context, password, authResponse);
            return true;
        } catch (ApiException exception) {
            context.getTerminal().error(exception.getMessage());
            context.getTerminal().pressEnterToContinue();
            return false;
        }
    }

    private String collectUsername(AppContext context) {
        return context.getTerminal().prompt("Username");
    }

    private String collectPassword(AppContext context) {
        return context.getTerminal().promptPassword("Password");
    }

    private AuthResponse authenticate(AppContext context, String username, String password) {
        return new AuthApiService(context).login(username, password);
    }

    private void handlePostLoginRedirect(AppContext context, String enteredPassword, AuthResponse authResponse) {
        context.setJwtToken(authResponse.getAccessToken());

        if (authResponse.isMustChangePassword()) {
            new ForcePasswordChangeScreen(enteredPassword).show(context);
        } else {
            PostLoginRouter.routeToDashboard(context);
        }
    }
}
