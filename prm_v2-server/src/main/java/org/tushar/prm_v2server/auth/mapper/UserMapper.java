package org.tushar.prm_v2server.auth.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.tushar.prm_v2server.auth.dto.request.RegisterRequest;
import org.tushar.prm_v2server.auth.dto.response.UserResponse;
import org.tushar.prm_v2server.auth.entity.User;
import org.tushar.prm_v2server.auth.entity.UserRole;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "isActive", ignore = true)
    @Mapping(target = "passwordExpiryDate", ignore = true)
    @Mapping(target = "userRoles", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    User toEntity(RegisterRequest request);

    @Mapping(source = "userRoles", target = "roles")
    UserResponse toResponse(User user);

    default String mapRoleName(UserRole userRole) {
        return userRole.getRole().getName();
    }
}
