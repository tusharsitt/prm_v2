package com.tushar.prmclient.screen.admin;

import java.util.List;

import com.tushar.prmclient.api.ApiException;
import com.tushar.prmclient.api.employee.EmployeeApiService;
import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.dto.employee.EmployeeSkillResponse;
import com.tushar.prmclient.screen.AppScreen;
import com.tushar.prmclient.util.InputValidator;

public class ManageEmployeeSkillsScreen implements AppScreen {

    private static final String SCREEN_TITLE = "MANAGE SKILLS";
    private static final String EMPLOYEE_ID_LABEL = "Enter Employee ID";
    private static final String INVALID_ID_MESSAGE = "Enter a valid positive numeric ID.";
    private static final String CURRENT_SKILLS_HEADER = "Current Skills:";
    private static final String NO_SKILLS_MESSAGE = "  (none assigned yet)";
    private static final String MENU_OPTION_LABEL = "Enter option";

    private static final int MENU_OPTION_ADD_SKILL = 1;
    private static final int MENU_OPTION_UPDATE_PROFICIENCY = 2;
    private static final int MENU_OPTION_REMOVE_SKILL = 3;
    private static final int MENU_OPTION_BACK = 4;

    @Override
    public void show(AppContext context) {
        context.getTerminal().clearScreen();
        context.getTerminal().boxHeader(SCREEN_TITLE);
        Long employeeId = collectEmployeeId(context);

        while (true) {
            context.getTerminal().clearScreen();
            context.getTerminal().boxHeader(SCREEN_TITLE);

            List<EmployeeSkillResponse> skills = fetchSkills(context, employeeId);
            if (skills == null) {
                return;
            }
            displaySkills(context, skills);

            displayMenu(context);
            int choice = context.getTerminal().promptChoice(MENU_OPTION_LABEL, MENU_OPTION_ADD_SKILL, MENU_OPTION_BACK);

            if (choice == MENU_OPTION_ADD_SKILL) {
                new AddEmployeeSkillScreen(employeeId).show(context);
            } else if (choice == MENU_OPTION_UPDATE_PROFICIENCY) {
                new UpdateEmployeeSkillProficiencyScreen(employeeId, skills).show(context);
            } else if (choice == MENU_OPTION_REMOVE_SKILL) {
                new RemoveEmployeeSkillScreen(employeeId, skills).show(context);
            } else {
                return;
            }
        }
    }

    private Long collectEmployeeId(AppContext context) {
        while (true) {
            String input = context.getTerminal().prompt(EMPLOYEE_ID_LABEL);
            if (InputValidator.isPositiveLong(input)) {
                return Long.parseLong(input);
            }
            context.getTerminal().error(INVALID_ID_MESSAGE);
        }
    }

    private List<EmployeeSkillResponse> fetchSkills(AppContext context, Long employeeId) {
        try {
            return new EmployeeApiService(context).getSkillsForEmployee(employeeId);
        } catch (ApiException exception) {
            context.getTerminal().error(exception.getMessage());
            context.getTerminal().pressEnterToContinue();
            return null;
        }
    }

    private void displaySkills(AppContext context, List<EmployeeSkillResponse> skills) {
        context.getTerminal().println(CURRENT_SKILLS_HEADER);
        if (skills.isEmpty()) {
            context.getTerminal().println(NO_SKILLS_MESSAGE);
        }
        for (int index = 0; index < skills.size(); index++) {
            EmployeeSkillResponse skill = skills.get(index);
            context.getTerminal().println(
                    "  " + (index + 1) + ".  " + skill.getSkillName() + "  (" + skill.getProficiency() + ")");
        }
        context.getTerminal().divider();
    }

    private void displayMenu(AppContext context) {
        context.getTerminal().menuItem(MENU_OPTION_ADD_SKILL, "Add Skill");
        context.getTerminal().menuItem(MENU_OPTION_UPDATE_PROFICIENCY, "Update Proficiency Level");
        context.getTerminal().menuItem(MENU_OPTION_REMOVE_SKILL, "Remove Skill");
        context.getTerminal().menuItem(MENU_OPTION_BACK, "Back");
    }
}
