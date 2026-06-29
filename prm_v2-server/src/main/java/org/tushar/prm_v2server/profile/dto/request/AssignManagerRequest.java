package org.tushar.prm_v2server.profile.dto.request;

import jakarta.validation.constraints.NotNull;

public record AssignManagerRequest(

        @NotNull(message = "Manager id is required")
        Long managerId
) {
}
