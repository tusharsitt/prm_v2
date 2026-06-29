package com.tushar.prmclient.screen.admin;

import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.screen.AppScreen;

public class ManageEmployeesScreen implements AppScreen {

    private static final String SCREEN_TITLE = "MANAGE EMPLOYEES";
    private static final String MENU_OPTION_LABEL = "Enter option";
    private static final String NOT_IMPLEMENTED_MESSAGE = "This feature is not implemented yet.";

    private static final int MENU_OPTION_VIEW_ALL_EMPLOYEES = 1;
    private static final int MENU_OPTION_UPDATE_EMPLOYEE = 2;
    private static final int MENU_OPTION_DEACTIVATE_EMPLOYEE = 3;
    private static final int MENU_OPTION_MANAGE_EMPLOYEE_SKILLS = 4;
    private static final int MENU_OPTION_ASSIGN_MANAGER = 5;
    private static final int MENU_OPTION_BACK = 6;

    @Override
    public void show(AppContext context) {
        while (true) {
            context.getTerminal().clearScreen();
            displayMenu(context);
            int choice = context.getTerminal()
                    .promptChoice(MENU_OPTION_LABEL, MENU_OPTION_VIEW_ALL_EMPLOYEES, MENU_OPTION_BACK);

            if (choice == MENU_OPTION_VIEW_ALL_EMPLOYEES) {
                new EmployeeListScreen().show(context);
            } else if (choice == MENU_OPTION_DEACTIVATE_EMPLOYEE) {
                new DeactivateEmployeeScreen().show(context);
            } else if (choice == MENU_OPTION_MANAGE_EMPLOYEE_SKILLS) {
                new ManageEmployeeSkillsScreen().show(context);
            } else if (choice == MENU_OPTION_ASSIGN_MANAGER) {
                new AssignManagerScreen().show(context);
            } else if (choice == MENU_OPTION_BACK) {
                return;
            } else {
                showNotImplemented(context);
            }
        }
    }

    private void displayMenu(AppContext context) {
        context.getTerminal().boxHeader(SCREEN_TITLE);
        context.getTerminal().menuItem(MENU_OPTION_VIEW_ALL_EMPLOYEES, "View All Employees");
        context.getTerminal().menuItem(MENU_OPTION_UPDATE_EMPLOYEE, "Update Employee");
        context.getTerminal().menuItem(MENU_OPTION_DEACTIVATE_EMPLOYEE, "Deactivate Employee");
        context.getTerminal().menuItem(MENU_OPTION_MANAGE_EMPLOYEE_SKILLS, "Manage Employee Skills");
        context.getTerminal().menuItem(MENU_OPTION_ASSIGN_MANAGER, "Assign Manager");
        context.getTerminal().menuItem(MENU_OPTION_BACK, "Back");
    }

    private void showNotImplemented(AppContext context) {
        context.getTerminal().info(NOT_IMPLEMENTED_MESSAGE);
        context.getTerminal().pressEnterToContinue();
    }
}
