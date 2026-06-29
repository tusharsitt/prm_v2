package org.tushar.prm_v2server.employee.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.tushar.prm_v2server.employee.dto.response.EmployeeResponse;
import org.tushar.prm_v2server.employee.entity.EmployeeDetails;
import org.tushar.prm_v2server.profile.entity.UserProfile;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    @Mapping(target = "employeeId", source = "employeeDetails.employeeId")
    @Mapping(target = "fullName", source = "employeeDetails.user.fullName")
    @Mapping(target = "status", source = "employeeDetails.status")
    @Mapping(target = "department", source = "department")
    EmployeeResponse toResponse(EmployeeDetails employeeDetails, UserProfile.Department department);
}
