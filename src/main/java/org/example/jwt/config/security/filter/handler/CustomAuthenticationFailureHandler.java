package org.example.jwt.config.security.filter.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.jwt.error.code.SignErrorCode;
import org.example.jwt.error.model.ErrorResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;

import java.io.IOException;

public class CustomAuthenticationFailureHandler implements AuthenticationFailureHandler {
    private final ObjectMapper objectMapper = new ObjectMapper();
    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException, ServletException {
        ErrorResponse resp = new ErrorResponse(SignErrorCode.AUTHENTICATION_FAIL);

        response.setContentType("application/json");
        response.setStatus(resp.getStatusCode());
        response.getWriter().write(objectMapper.writeValueAsString(resp));

    }
}
