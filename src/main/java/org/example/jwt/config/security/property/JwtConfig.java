package org.example.jwt.config.security.property;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties("jwt")
@Getter
@Setter
public class JwtConfig {
    private String secretKey;
    private String issuer;
    private AuthHeader authHeader;
    private Long accessTokenExpired;
    private Long refreshTokenExpired;

    @Getter
    @Setter
    public static class AuthHeader{
        private String authKey;
        private String authValuePrefix;
    }
}
