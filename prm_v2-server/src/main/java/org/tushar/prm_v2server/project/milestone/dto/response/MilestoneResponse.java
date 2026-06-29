package org.tushar.prm_v2server.project.milestone.dto.response;

import java.time.LocalDate;

import org.tushar.prm_v2server.project.milestone.entity.Milestone.MilestoneStatus;

public record MilestoneResponse(
        Long id,
        Long projectId,
        String name,
        LocalDate dueDate,
        Integer storyPoint,
        MilestoneStatus status
) {
}
