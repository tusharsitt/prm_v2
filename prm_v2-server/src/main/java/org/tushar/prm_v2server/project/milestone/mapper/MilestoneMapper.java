package org.tushar.prm_v2server.project.milestone.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.tushar.prm_v2server.project.milestone.dto.response.MilestoneResponse;
import org.tushar.prm_v2server.project.milestone.entity.Milestone;

@Mapper(componentModel = "spring")
public interface MilestoneMapper {

    @Mapping(target = "projectId", source = "project.id")
    MilestoneResponse toResponse(Milestone milestone);
}
