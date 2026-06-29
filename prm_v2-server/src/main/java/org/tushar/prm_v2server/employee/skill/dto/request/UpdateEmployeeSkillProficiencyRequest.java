package org.tushar.prm_v2server.employee.skill.dto.request;

import org.tushar.prm_v2server.employee.skill.entity.EmployeeSkill;

import jakarta.validation.constraints.NotNull;

public record UpdateEmployeeSkillProficiencyRequest(

        @NotNull(message = "Proficiency is required")
        EmployeeSkill.Proficiency proficiency
) {
}
