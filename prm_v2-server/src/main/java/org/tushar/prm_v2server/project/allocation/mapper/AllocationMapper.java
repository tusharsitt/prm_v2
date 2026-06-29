package org.tushar.prm_v2server.project.allocation.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.tushar.prm_v2server.project.allocation.dto.response.AllocationResponse;
import org.tushar.prm_v2server.project.allocation.entity.Allocation;

@Mapper(componentModel = "spring")
public interface AllocationMapper {

    @Mapping(target = "employeeId", source = "employee.employeeId")
    @Mapping(target = "employeeName", source = "employee.user.fullName")
    @Mapping(target = "projectId", source = "project.id")
    @Mapping(target = "projectName", source = "project.name")
    AllocationResponse toResponse(Allocation allocation);
}
