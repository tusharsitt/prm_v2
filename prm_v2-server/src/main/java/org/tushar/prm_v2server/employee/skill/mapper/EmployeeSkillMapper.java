package org.tushar.prm_v2server.employee.skill.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.tushar.prm_v2server.employee.skill.dto.response.EmployeeSkillResponse;
import org.tushar.prm_v2server.employee.skill.entity.EmployeeSkill;

@Mapper(componentModel = "spring")
public interface EmployeeSkillMapper {

    @Mapping(target = "skillId", source = "skill.id")
    @Mapping(target = "skillName", source = "skill.name")
    @Mapping(target = "category", source = "skill.category")
    EmployeeSkillResponse toResponse(EmployeeSkill employeeSkill);
}
