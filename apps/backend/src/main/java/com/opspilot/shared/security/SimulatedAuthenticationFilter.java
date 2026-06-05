package com.opspilot.shared.security;

import com.opspilot.identity.domain.UserRole;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.UUID;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

public class SimulatedAuthenticationFilter extends OncePerRequestFilter {

    private static final String ORGANIZATION_HEADER = "X-Organization-Id";
    private static final String USER_EMAIL_HEADER = "X-User-Email";
    private static final String USER_ROLE_HEADER = "X-User-Role";

    private final SecurityProperties properties;

    public SimulatedAuthenticationFilter(SecurityProperties properties) {
        this.properties = properties;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
        throws ServletException, IOException {
        CurrentUser currentUser = resolveCurrentUser(request);
        CurrentUserContext.set(currentUser);
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
            currentUser.email(),
            null,
            List.of(new SimpleGrantedAuthority("ROLE_" + currentUser.role().name()))
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        try {
            filterChain.doFilter(request, response);
        } finally {
            CurrentUserContext.clear();
            SecurityContextHolder.clearContext();
        }
    }

    private CurrentUser resolveCurrentUser(HttpServletRequest request) {
        UUID organizationId = parseOrganizationId(request.getHeader(ORGANIZATION_HEADER));
        String email = valueOrDefault(request.getHeader(USER_EMAIL_HEADER), properties.defaultUserEmail());
        UserRole role = parseRole(request.getHeader(USER_ROLE_HEADER));
        return new CurrentUser(organizationId, email, role);
    }

    private UUID parseOrganizationId(String value) {
        if (value == null || value.isBlank()) {
            return properties.defaultOrganizationId();
        }
        return UUID.fromString(value);
    }

    private UserRole parseRole(String value) {
        if (value == null || value.isBlank()) {
            return properties.defaultUserRole();
        }
        return UserRole.valueOf(value.trim().toUpperCase());
    }

    private String valueOrDefault(String value, String defaultValue) {
        return value == null || value.isBlank() ? defaultValue : value;
    }
}
