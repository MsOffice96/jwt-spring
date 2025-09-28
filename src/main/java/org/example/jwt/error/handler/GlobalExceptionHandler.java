package org.example.jwt.error.handler;

import lombok.extern.slf4j.Slf4j;
import org.example.jwt.error.code.JwtErrorCode;
import org.example.jwt.error.code.SignErrorCode;
import org.example.jwt.error.exception.jwt.JwtCustomException;
import org.example.jwt.error.exception.sign.SignException;
import org.example.jwt.error.model.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(SignException.class)
    public ResponseEntity<ErrorResponse> handleSignException(SignException signException){
        log.error("[SignException] {}", signException.getMessage());
        SignErrorCode signErrorCode = signException.getSignErrorCode();
        return ResponseEntity.status(signErrorCode.getHttpStatus())
                .body(new ErrorResponse(signErrorCode));
    }

    @ExceptionHandler(JwtCustomException.class)
    public ResponseEntity<ErrorResponse> handleJwtCustomException(JwtCustomException jwtCustomException){
        log.error("[JwtException] {}", jwtCustomException.getMessage());
        JwtErrorCode jwtErrorCode = jwtCustomException.getJwtErrorCode();
        return ResponseEntity.status(jwtErrorCode.getHttpStatus())
                .body(new ErrorResponse(jwtErrorCode));
    }
}
