package org.tushar.prm_v2server.auth.mapper;

import org.mapstruct.Mapper;
import org.tushar.prm_v2server.auth.dto.response.RoleResponse;
import org.tushar.prm_v2server.auth.entity.Role;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    RoleResponse toResponse(Role role);
}
