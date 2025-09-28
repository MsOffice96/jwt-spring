package org.example.jwt.config.security.filter.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Claims;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.jwt.config.security.module.jwt.issuer.JwtProvider;
import org.example.jwt.config.security.module.jwt.storage.JwtDBManager;
import org.example.jwt.dto.jwt.Token;
import org.example.jwt.entity.MemberEntity;
import org.example.jwt.entity.TokenEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * used "/v1/auth/sign/in"
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {
    private final ObjectMapper objectMapper;
    private final JwtDBManager jwtDBManager;
    private final JwtProvider jwtProvider;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        log.info("Auth Success");

        MemberEntity memberEntity = (MemberEntity) authentication.getPrincipal();

        jwtDBManager.findActiveTokenByMemberPk(memberEntity.getId())
                .ifPresent(e->jwtDBManager.deleteActiveToken(e.getId()));

        Token token = jwtProvider.generateToken(memberEntity.getLoginId(), memberEntity.getId());
        TokenEntity tokenEntity = jwtDBManager.saveToken(memberEntity, token);
        sendJsonResponse(response, HttpStatus.OK, new Token(tokenEntity));
    }

    private void sendJsonResponse(HttpServletResponse response, HttpStatus status, Object body) throws IOException {
        response.setStatus(status.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(objectMapper.writeValueAsString(body));
    }
}
