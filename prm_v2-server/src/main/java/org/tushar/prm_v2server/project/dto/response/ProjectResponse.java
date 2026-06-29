package org.tushar.prm_v2server.project.dto.response;

import java.time.LocalDate;

import org.tushar.prm_v2server.project.entity.Project.ProjectStatus;

public record ProjectResponse(
        Long id,
        String name,
        String description,
        LocalDate startDate,
        LocalDate endDate,
        ProjectStatus status,
        Long managerId,
        String managerName,
        Integer totalStoryPoints,
        Integer completedStoryPoints
) {
}
