package org.tushar.prm_v2server.skill.mapper;

import org.mapstruct.Mapper;
import org.tushar.prm_v2server.skill.dto.response.SkillResponse;
import org.tushar.prm_v2server.skill.entity.Skill;

@Mapper(componentModel = "spring")
public interface SkillMapper {

    SkillResponse toResponse(Skill skill);
}
