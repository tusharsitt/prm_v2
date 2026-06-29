package com.tushar.prmclient.screen.auth;

import com.tushar.prmclient.api.ApiException;
import com.tushar.prmclient.api.auth.AuthApiService;
import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.dto.auth.AuthResponse;
import com.tushar.prmclient.screen.AppScreen;
import com.tushar.prmclient.util.InputValidator;

public class ForcePasswordChangeScreen implements AppScreen {

    private static final String SCREEN_TITLE = "CHANGE PASSWORD";
    private static final String SCREEN_SUBTITLE = "You must set a new password to continue.";
    private static final String PASSWORD_UPDATED_MESSAGE = "Password updated. Welcome! ✓";
    private static final String BLANK_PASSWORD_MESSAGE = "Password is required.";
    private static final String WEAK_PASSWORD_MESSAGE =
            "Password must be at least 8 characters, with one uppercase letter and one number.";
    private static final String PASSWORDS_DO_NOT_MATCH_MESSAGE = "Confirmation does not match the new password.";

    private final String currentPassword;

    public ForcePasswordChangeScreen(String currentPassword) {
        this.currentPassword = currentPassword;
    }

    @Override
    public void show(AppContext context) {
        context.getTerminal().clearScreen();
        context.getTerminal().boxHeader(SCREEN_TITLE, SCREEN_SUBTITLE);

        while (true) {
            String newPassword = collectNewPassword(context);
            collectConfirmPassword(context, newPassword);

            if (submitPasswordChange(context, newPassword)) {
                return;
            }
        }
    }

    private String collectNewPassword(AppContext context) {
        while (true) {
            String newPassword = context.getTerminal().promptPassword("New Password");
            if (!InputValidator.isNonBlank(newPassword)) {
                context.getTerminal().error(BLANK_PASSWORD_MESSAGE);
                continue;
            }
            if (!InputValidator.isStrongPassword(newPassword)) {
                context.getTerminal().error(WEAK_PASSWORD_MESSAGE);
                continue;
            }
            return newPassword;
        }
    }

    private String collectConfirmPassword(AppContext context, String newPassword) {
        while (true) {
            String confirmPassword = context.getTerminal().promptPassword("Confirm Password");
            if (!InputValidator.isNonBlank(confirmPassword)) {
                context.getTerminal().error(BLANK_PASSWORD_MESSAGE);
                continue;
            }
            if (!confirmPassword.equals(newPassword)) {
                context.getTerminal().error(PASSWORDS_DO_NOT_MATCH_MESSAGE);
                continue;
            }
            return confirmPassword;
        }
    }

    private boolean submitPasswordChange(AppContext context, String newPassword) {
        try {
            AuthResponse authResponse = new AuthApiService(context).changePassword(currentPassword, newPassword);
            context.setJwtToken(authResponse.getAccessToken());
            context.getTerminal().success(PASSWORD_UPDATED_MESSAGE);
            context.getTerminal().pressEnterToContinue();
            PostLoginRouter.routeToDashboard(context);
            return true;
        } catch (ApiException exception) {
            context.getTerminal().error(exception.getMessage());
            context.getTerminal().pressEnterToContinue();
            return false;
        }
    }
}
