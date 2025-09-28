package org.example.jwt.dto.sign;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SignUpReq {
    private String userName;
    private String userPhoneNumber;
    private String userId;
    private String userPassword;
}
