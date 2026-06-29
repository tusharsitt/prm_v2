package org.tushar.prm_v2server.auth.dto.response;

import java.util.List;

public record UserResponse(
        Long id,
        String fullName,
        String username,
        String email,
        Boolean isActive,
        List<String> roles
) {
}
