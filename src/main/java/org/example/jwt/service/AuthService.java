package org.example.jwt.service;

import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.jwt.config.security.module.jwt.issuer.JwtProvider;
import org.example.jwt.config.security.module.jwt.issuer.JwtTokenType;
import org.example.jwt.config.security.module.jwt.storage.JwtDBManager;
import org.example.jwt.config.security.module.jwt.validator.JwtParser;
import org.example.jwt.config.security.module.jwt.validator.JwtValidator;
import org.example.jwt.dto.jwt.RefreshTokenReq;
import org.example.jwt.dto.jwt.Token;
import org.example.jwt.dto.sign.SignUpReq;
import org.example.jwt.dto.sign.SignUpResp;
import org.example.jwt.entity.MemberEntity;
import org.example.jwt.entity.TokenEntity;
import org.example.jwt.error.code.SignErrorCode;
import org.example.jwt.error.exception.sign.SignException;
import org.example.jwt.repository.MemberRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final JwtParser jwtParser;
    private final JwtValidator jwtValidator;
    private final JwtDBManager jwtDBManager;

    @Transactional
    public SignUpResp signUp(SignUpReq signUpReq) {
        // todo add validation... etc
        memberRepository.findByLoginId(signUpReq.getUserId())
                .ifPresent(memberEntity -> {throw new SignException(SignErrorCode.DUPLICATED_USER);});

        MemberEntity memberEntity = new MemberEntity(
                signUpReq.getUserId(),
                passwordEncoder.encode(signUpReq.getUserPassword()),
                signUpReq.getUserName(),
                signUpReq.getUserPhoneNumber()
        );
        MemberEntity save = memberRepository.save(memberEntity);

        return new SignUpResp(save);
    }

    /**
     * policy 필요한 부분 인듯
     *
     * @param refreshTokenReq
     */
    @Transactional
    public Token refreshToken(RefreshTokenReq refreshTokenReq) {

        // 이미 로그아웃된 refreshToken 인지 확인 (deleted At 으로 판단)
        TokenEntity tokenEntity = jwtDBManager.findByRefreshToken(refreshTokenReq.getRefreshToken());
        // parsToken (io.jsonwebtoken)
        Claims claims = jwtParser.parseToken(tokenEntity.getRefreshToken());
        // validate
        jwtValidator.validateToken(claims, JwtTokenType.REFRESH);
        // delete request token entity
        jwtDBManager.deleteActiveToken(tokenEntity.getId());
        // jwtProvider
        MemberEntity memberEntity = tokenEntity.getMemberEntity();
        Token token = jwtProvider.generateToken(memberEntity.getLoginId(), memberEntity.getId());
        // save new Token
        TokenEntity newGeneratedToken = jwtDBManager.saveToken(memberEntity, token);
        return new Token(newGeneratedToken);
    }
}
