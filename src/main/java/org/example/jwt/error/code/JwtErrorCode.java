package org.example.jwt.error.code;

import org.springframework.http.HttpStatus;

public enum JwtErrorCode implements ErrorCode{
    INVALID_JWT(HttpStatus.FORBIDDEN, "invalid json web token"), // jwt library exception (io.jsonwentoken)
    HEADER_KEY_NOT_FOUND(HttpStatus.FORBIDDEN, "request header dose not contain an authorization token key"),
    HEADER_VALUE_CONTAIN_INVALID_PREFIX(HttpStatus.FORBIDDEN, "authentication header value contains other prefix"),
    EXPIRED_TOKEN(HttpStatus.FORBIDDEN, "Token expired. Please sign in again or request a refresh token"),
    INVALID_ISSUER(HttpStatus.FORBIDDEN, "token issuer exception"),
    INVALID_TYPE(HttpStatus.FORBIDDEN, "token type exception"),
    NOT_EXIST_TOKEN(HttpStatus.FORBIDDEN, "not exist token"),
    REVOKED_TOKEN(HttpStatus.FORBIDDEN, "revoked token"),
    INVALID_SIGNATURE(HttpStatus.FORBIDDEN, "invalid signature"),
    UNSUPPORTED_FORMAT(HttpStatus.FORBIDDEN, "unsupported format"),
    MALFORMED_FORMAT(HttpStatus.FORBIDDEN, "malformed format")
    ;

    private final HttpStatus httpStatus;
    private final String message;

    JwtErrorCode(HttpStatus httpStatus, String message) {
        this.httpStatus = httpStatus;
        this.message = message;
    }

    @Override
    public HttpStatus getHttpStatus() {
        return this.httpStatus;
    }

    @Override
    public String getName() {
        return this.name();
    }

    @Override
    public String getMessage() {
        return this.message;
    }
}
