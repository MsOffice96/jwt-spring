package org.example.jwt.error.exception.jwt;

import org.example.jwt.error.code.JwtErrorCode;

public class JwtCustomException extends RuntimeException{
    private final JwtErrorCode jwtErrorCode;

    public JwtCustomException(JwtErrorCode jwtErrorCode) {
        super(jwtErrorCode.getMessage());
        this.jwtErrorCode = jwtErrorCode;
    }

    public JwtErrorCode getJwtErrorCode() {
        return jwtErrorCode;
    }
}
