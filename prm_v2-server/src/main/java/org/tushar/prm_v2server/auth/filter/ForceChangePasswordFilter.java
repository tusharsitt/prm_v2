package org.tushar.prm_v2server.auth.filter;

import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ForceChangePasswordFilter extends OncePerRequestFilter {

    private static final String CHANGE_PASSWORD_PATH = "/users/me/password";

    private final ObjectMapper objectMapper;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        boolean isChangePasswordRequest = "PUT".equalsIgnoreCase(request.getMethod())
                && CHANGE_PASSWORD_PATH.equals(request.getRequestURI());
        boolean mustChangePassword = Boolean.TRUE.equals(
                request.getAttribute(JwtAuthenticationFilter.MUST_CHANGE_PASSWORD_ATTRIBUTE));

        if (mustChangePassword && !isChangePasswordRequest) {
            ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.FORBIDDEN,
                    "Password change is required before accessing this resource");
            response.setStatus(HttpStatus.FORBIDDEN.value());
            response.setContentType(MediaType.APPLICATION_PROBLEM_JSON_VALUE);
            response.getWriter().write(objectMapper.writeValueAsString(problemDetail));
            return;
        }
        filterChain.doFilter(request, response);
    }
}
