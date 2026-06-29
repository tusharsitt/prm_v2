package org.tushar.prm_v2server.project.dto.request;

import java.time.LocalDate;

import org.tushar.prm_v2server.project.entity.Project.ProjectStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateProjectRequest(
        @NotBlank String name,
        String description,
        @NotNull LocalDate startDate,
        LocalDate endDate,
        @NotNull ProjectStatus status,
        @NotNull Long managerId
) {
}
