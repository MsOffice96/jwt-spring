package org.example.jwt.error.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import org.example.jwt.error.code.ErrorCode;

@NoArgsConstructor
@Getter
public class ErrorResponse {
    private String errorName;
    private int statusCode;
    private String message;

    public ErrorResponse(ErrorCode errorCode) {
        this.errorName = errorCode.getName();
        this.statusCode = errorCode.getHttpStatus().value();
        this.message = errorCode.getMessage();
    }

    public ErrorResponse(String errorName, int statusCode, String message) {
        this.errorName = errorName;
        this.statusCode = statusCode;
        this.message = message;
    }
}
