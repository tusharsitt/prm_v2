package com.tushar.prmclient.screen.admin;

import java.util.List;

import com.tushar.prmclient.api.ApiException;
import com.tushar.prmclient.api.employee.EmployeeApiService;
import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.dto.employee.AddEmployeeSkillRequest;
import com.tushar.prmclient.dto.employee.Proficiency;
import com.tushar.prmclient.dto.employee.SkillResponse;
import com.tushar.prmclient.screen.AppScreen;

public class AddEmployeeSkillScreen implements AppScreen {

    private static final String SKILL_PROMPT_LABEL = "Skill";
    private static final String PROFICIENCY_PROMPT_LABEL = "Proficiency Level";
    private static final String SUCCESS_MESSAGE = "Skill added. ✓";

    private final Long employeeId;

    public AddEmployeeSkillScreen(Long employeeId) {
        this.employeeId = employeeId;
    }

    @Override
    public void show(AppContext context) {
        context.getTerminal().clearScreen();

        List<SkillResponse> skills = fetchAvailableSkills(context);
        if (skills == null || skills.isEmpty()) {
            return;
        }

        Long skillId = collectSkillSelection(context, skills);
        Proficiency proficiency = collectProficiencySelection(context);

        submitSkill(context, skillId, proficiency);
    }

    private List<SkillResponse> fetchAvailableSkills(AppContext context) {
        try {
            return new EmployeeApiService(context).getAllSkills();
        } catch (ApiException exception) {
            context.getTerminal().error(exception.getMessage());
            context.getTerminal().pressEnterToContinue();
            return null;
        }
    }

    private Long collectSkillSelection(AppContext context, List<SkillResponse> skills) {
        for (int index = 0; index < skills.size(); index++) {
            SkillResponse skill = skills.get(index);
            context.getTerminal().menuItem(index + 1, skill.getName() + "  (" + skill.getCategory() + ")");
        }
        int selection = context.getTerminal().promptChoice(SKILL_PROMPT_LABEL, 1, skills.size());
        return skills.get(selection - 1).getId();
    }

    private Proficiency collectProficiencySelection(AppContext context) {
        Proficiency[] proficiencyLevels = Proficiency.values();
        for (int index = 0; index < proficiencyLevels.length; index++) {
            context.getTerminal().menuItem(index + 1, proficiencyLevels[index].name());
        }
        int selection = context.getTerminal().promptChoice(PROFICIENCY_PROMPT_LABEL, 1, proficiencyLevels.length);
        return proficiencyLevels[selection - 1];
    }

    private void submitSkill(AppContext context, Long skillId, Proficiency proficiency) {
        try {
            new EmployeeApiService(context).addSkill(employeeId, new AddEmployeeSkillRequest(skillId, proficiency));
            context.getTerminal().success(SUCCESS_MESSAGE);
        } catch (ApiException exception) {
            context.getTerminal().error(exception.getMessage());
        }
        context.getTerminal().pressEnterToContinue();
    }
}
