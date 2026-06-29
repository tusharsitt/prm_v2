package org.tushar.prm_v2server.project.allocation.dto.response;

import java.time.LocalDate;

public record AllocationResponse(
        Long id,
        Long employeeId,
        String employeeName,
        Long projectId,
        String projectName,
        LocalDate startDate,
        LocalDate endDate,
        Integer bandwidthPercentage
) {
}
