package org.tushar.prm_v2server.project.milestone.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateMilestoneRequest(
        @NotBlank String name,
        @NotNull @FutureOrPresent LocalDate dueDate,
        @NotNull @Min(1) Integer storyPoint
) {
}
