package org.example.jwt.config.security.filter;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.jwt.error.code.ErrorCode;
import org.example.jwt.error.code.JwtErrorCode;
import org.example.jwt.error.exception.jwt.JwtCustomException;
import org.example.jwt.error.exception.sign.SignException;
import org.example.jwt.error.model.ErrorResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

// todo develop Jwt Exception Filter
@Component
@Slf4j
@RequiredArgsConstructor
public class JwtExceptionFilter extends OncePerRequestFilter {
    private final ObjectMapper objectMapper;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        log.info("JwtErrorCode Filter: {}", request.getRequestURI());
        try {
            filterChain.doFilter(request, response);
        }catch (JwtCustomException e){ // throw error from custom
            log.error("",e);
            sendResponse(response, e.getJwtErrorCode());
        }catch (SignException e){ // from CustomUserDetailsService
            log.error("",e);
            sendResponse(response, e.getSignErrorCode());
        }catch (ExpiredJwtException | UnsupportedJwtException | MalformedJwtException | SignatureException | IllegalArgumentException e){
            // throw error from io.jsonwentoken
            log.error("", e);
            sendResponse(response, JwtErrorCode.INVALID_JWT);
        } catch (Exception e){
            log.error("", e);
            throw e;
        }
    }

    private void sendResponse(HttpServletResponse httpServletResponse, ErrorCode errorCode) throws IOException {
        ErrorResponse errorResponse = new ErrorResponse(errorCode);
        httpServletResponse.setStatus(errorCode.getHttpStatus().value());
        httpServletResponse.setContentType("application/json");
        httpServletResponse.getWriter().write(objectMapper.writeValueAsString(errorResponse));
    }
}
