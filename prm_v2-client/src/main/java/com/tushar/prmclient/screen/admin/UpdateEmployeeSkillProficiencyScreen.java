package com.tushar.prmclient.screen.admin;

import java.util.List;

import com.tushar.prmclient.api.ApiException;
import com.tushar.prmclient.api.employee.EmployeeApiService;
import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.dto.employee.EmployeeSkillResponse;
import com.tushar.prmclient.dto.employee.Proficiency;
import com.tushar.prmclient.dto.employee.UpdateEmployeeSkillProficiencyRequest;
import com.tushar.prmclient.screen.AppScreen;

public class UpdateEmployeeSkillProficiencyScreen implements AppScreen {

    private static final String SKILL_PROMPT_LABEL = "Skill";
    private static final String PROFICIENCY_PROMPT_LABEL = "New Proficiency Level";
    private static final String NO_SKILLS_MESSAGE = "This employee has no skills assigned yet.";
    private static final String SUCCESS_MESSAGE = "Proficiency updated. ✓";

    private final Long employeeId;
    private final List<EmployeeSkillResponse> currentSkills;

    public UpdateEmployeeSkillProficiencyScreen(Long employeeId, List<EmployeeSkillResponse> currentSkills) {
        this.employeeId = employeeId;
        this.currentSkills = currentSkills;
    }

    @Override
    public void show(AppContext context) {
        context.getTerminal().clearScreen();

        if (currentSkills.isEmpty()) {
            context.getTerminal().info(NO_SKILLS_MESSAGE);
            context.getTerminal().pressEnterToContinue();
            return;
        }

        Long skillId = collectSkillSelection(context);
        Proficiency proficiency = collectProficiencySelection(context);

        submitUpdate(context, skillId, proficiency);
    }

    private Long collectSkillSelection(AppContext context) {
        for (int index = 0; index < currentSkills.size(); index++) {
            EmployeeSkillResponse skill = currentSkills.get(index);
            context.getTerminal().menuItem(index + 1, skill.getSkillName() + "  (" + skill.getProficiency() + ")");
        }
        int selection = context.getTerminal().promptChoice(SKILL_PROMPT_LABEL, 1, currentSkills.size());
        return currentSkills.get(selection - 1).getSkillId();
    }

    private Proficiency collectProficiencySelection(AppContext context) {
        Proficiency[] proficiencyLevels = Proficiency.values();
        for (int index = 0; index < proficiencyLevels.length; index++) {
            context.getTerminal().menuItem(index + 1, proficiencyLevels[index].name());
        }
        int selection = context.getTerminal().promptChoice(PROFICIENCY_PROMPT_LABEL, 1, proficiencyLevels.length);
        return proficiencyLevels[selection - 1];
    }

    private void submitUpdate(AppContext context, Long skillId, Proficiency proficiency) {
        try {
            new EmployeeApiService(context).updateSkillProficiency(
                    employeeId, skillId, new UpdateEmployeeSkillProficiencyRequest(proficiency));
            context.getTerminal().success(SUCCESS_MESSAGE);
        } catch (ApiException exception) {
            context.getTerminal().error(exception.getMessage());
        }
        context.getTerminal().pressEnterToContinue();
    }
}
