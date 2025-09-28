package org.example.jwt.error.code;

import org.springframework.http.HttpStatus;

public enum SignErrorCode implements ErrorCode{
    DUPLICATED_USER(HttpStatus.CONFLICT, "duplicate user"),
    ALREADY_SIGN_UP_USER(HttpStatus.BAD_REQUEST, "already sign up user"),
    USER_NOT_FOUND(HttpStatus.BAD_REQUEST, "user not found"),
    AUTHENTICATION_FAIL(HttpStatus.FORBIDDEN, "authentication fail")
    ;

    private final HttpStatus httpStatus;
    private final String message;

    SignErrorCode(HttpStatus httpStatus, String message) {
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
