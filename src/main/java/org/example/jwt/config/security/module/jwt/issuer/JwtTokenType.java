package org.example.jwt.config.security.module.jwt.issuer;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum JwtTokenType {
    ACCESS("access"),
    REFRESH("refresh");

    private final String claimValue;

    JwtTokenType(String claimValue) {
        this.claimValue = claimValue;
    }

    public static JwtTokenType fromClaimValue(String claimValue) {
        return Arrays.stream(values())
                .filter(tokenType -> tokenType.getClaimValue().equals(claimValue))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("UnKnown token type: " + claimValue));
    }
}
