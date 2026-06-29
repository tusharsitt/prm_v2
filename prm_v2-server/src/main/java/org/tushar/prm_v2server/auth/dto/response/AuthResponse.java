package org.tushar.prm_v2server.auth.dto.response;

public record AuthResponse(
        String accessToken,
        String tokenType,
        boolean mustChangePassword
) {
}
