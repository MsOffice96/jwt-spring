package org.example.jwt.config.security.filter.matcher;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class JwtSkipMatcher {
    private static final Set<String> SKIP_PATHS = Set.of(
            "/v1/auth/sign/up", // path : sign up
            "/v1/auth/token/refresh" // path : refresh token
    );

    public boolean shouldSkip(HttpServletRequest request){
        return SKIP_PATHS.contains(request.getRequestURI());
    }
}
