package org.example.jwt.controller;

import lombok.RequiredArgsConstructor;
import org.example.jwt.dto.jwt.RefreshTokenReq;
import org.example.jwt.dto.jwt.Token;
import org.example.jwt.dto.sign.SignUpReq;
import org.example.jwt.dto.sign.SignUpResp;
import org.example.jwt.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/sign/up")
    public ResponseEntity<SignUpResp> signUp(@RequestBody SignUpReq signUpReq){
        return ResponseEntity.ok(authService.signUp(signUpReq));
    }

//    @PostMapping("/sign/out")
//    public ResponseEntity<?> signOut(){
//        return null;
//    }

    @PostMapping("/token/refresh")
    public ResponseEntity<Token> refresh(@RequestBody RefreshTokenReq refreshTokenReq){
        Token token = authService.refreshToken(refreshTokenReq);
        return ResponseEntity.ok(token);
    }

}
