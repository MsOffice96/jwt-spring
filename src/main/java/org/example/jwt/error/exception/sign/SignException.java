package org.example.jwt.error.exception.sign;

import lombok.Getter;
import org.example.jwt.error.code.SignErrorCode;

@Getter
public class SignException extends RuntimeException {
    private final SignErrorCode signErrorCode;

    public SignException(SignErrorCode signErrorCode) {
        super(signErrorCode.getMessage());
        this.signErrorCode = signErrorCode;
    }
}
