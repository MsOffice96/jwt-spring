package org.example.jwt.config.security.module.jwt.extractor;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.jwt.config.security.property.JwtConfig;
import org.example.jwt.error.code.JwtErrorCode;
import org.example.jwt.error.exception.jwt.JwtCustomException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class JwtHeaderExtractor {

    private final JwtConfig jwtConfig;

    public String extractTokenFromHeader(HttpServletRequest httpServletRequest){
        JwtConfig.AuthHeader authHeaderProperty = jwtConfig.getAuthHeader();
        String authValue = httpServletRequest.getHeader(authHeaderProperty.getAuthKey());
        if (authValue == null){
            throw new JwtCustomException(JwtErrorCode.HEADER_KEY_NOT_FOUND);
        }
        if (!authValue.startsWith(authHeaderProperty.getAuthValuePrefix())){
            throw new JwtCustomException(JwtErrorCode.HEADER_VALUE_CONTAIN_INVALID_PREFIX);
        }
        return authValue.substring(authHeaderProperty.getAuthValuePrefix().length());
    }
}
