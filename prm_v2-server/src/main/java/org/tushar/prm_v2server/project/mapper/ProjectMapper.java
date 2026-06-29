package org.tushar.prm_v2server.project.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.tushar.prm_v2server.project.dto.response.ProjectResponse;
import org.tushar.prm_v2server.project.entity.Project;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    @Mapping(target = "managerId", source = "project.manager.id")
    @Mapping(target = "managerName", source = "managerName")
    @Mapping(target = "totalStoryPoints", source = "totalStoryPoints")
    @Mapping(target = "completedStoryPoints", source = "completedStoryPoints")
    ProjectResponse toResponse(Project project, String managerName, Integer totalStoryPoints,
                                Integer completedStoryPoints);
}
