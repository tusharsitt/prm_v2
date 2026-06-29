package org.tushar.prm_v2server.employee.dto.response;

import org.tushar.prm_v2server.employee.entity.EmployeeDetails;
import org.tushar.prm_v2server.profile.entity.UserProfile;

public record EmployeeResponse(
        Long employeeId,
        String fullName,
        UserProfile.Department department,
        EmployeeDetails.EmployeeStatus status
) {
}
