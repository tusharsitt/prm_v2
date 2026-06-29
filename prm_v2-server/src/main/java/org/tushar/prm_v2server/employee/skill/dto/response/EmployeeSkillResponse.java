package org.tushar.prm_v2server.employee.skill.dto.response;

import org.tushar.prm_v2server.employee.skill.entity.EmployeeSkill;
import org.tushar.prm_v2server.skill.entity.Skill;

public record EmployeeSkillResponse(
        Long skillId,
        String skillName,
        Skill.SkillCategory category,
        EmployeeSkill.Proficiency proficiency
) {
}
