package org.tushar.prm_v2server.project.milestone.dto.request;

import org.tushar.prm_v2server.project.milestone.entity.Milestone.MilestoneStatus;

import jakarta.validation.constraints.NotNull;

public record UpdateMilestoneStatusRequest(
        @NotNull MilestoneStatus status
) {
}
