package org.tushar.prm_v2server.skill.dto.response;

import org.tushar.prm_v2server.skill.entity.Skill;

public record SkillResponse(
        Long id,
        String name,
        Skill.SkillCategory category
) {
}
