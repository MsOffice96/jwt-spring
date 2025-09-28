package org.example.jwt.config.security.module.jwt.issuer;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.example.jwt.config.security.property.JwtConfig;
import org.example.jwt.dto.jwt.Token;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.*;

// Jwt 에 대한 발급 및 검증 역활만
@Component
@Slf4j
public class JwtProvider {

    private final JwtConfig jwtConfig;

    public JwtProvider(JwtConfig jwtConfig){
        this.jwtConfig = jwtConfig;
    }

//    public String generateToken(String userName){
//        return Jwts.builder()
//                .setSubject(userName) // 사용자 정보
//                .setIssuer(jwtConfig.getIssuer()) // 발급자
////                .setAudience("my-client") // 대상 클라이언트
////                .setId("123456") // JWT 고유 ID
//                .setIssuedAt(new Date()) // 발급 시간
//                .setExpiration(new Date(System.currentTimeMillis() + jwtConfig.getExpired())) // 만료 시간
//                .addClaims(Map.of("key", "value")) // 추가 클레임
//                .signWith(getKey(), SignatureAlgorithm.HS256) // 서명
//                .compact();
//    }

    public Token generateToken(String loginId, Long userPk){
        Token.TokenDetail accessToken = generateToken(loginId, userPk, jwtConfig.getAccessTokenExpired(), JwtTokenType.ACCESS);
        Token.TokenDetail refreshToken = generateToken(loginId, userPk, jwtConfig.getRefreshTokenExpired(), JwtTokenType.REFRESH);
        return new Token(accessToken, refreshToken);
    }

    private Token.TokenDetail generateToken(String loginId, Long dbPk, Long expired, JwtTokenType tokenType){
        Date expiredDate = new Date(System.currentTimeMillis()+expired);
        HashMap<String, Object> claimsMap = new HashMap<>();
        claimsMap.put(JwtCustomClaims.USER_DB_PK, dbPk); // 추가 클레임 (그냥 테스트용도)
        claimsMap.put(JwtCustomClaims.TOKEN_TYPE, tokenType.getClaimValue());

        String token = Jwts.builder()
                .setSubject(loginId) // 사용자 정보
                .setIssuer(jwtConfig.getIssuer())
                .setIssuedAt(new Date()) // 발급 시간
                .setExpiration(expiredDate) // 만료 시간
                .addClaims(claimsMap)
                .signWith(getKey(), SignatureAlgorithm.HS256) // 서명
                .compact();

        return new Token.TokenDetail(token, expiredDate);
    }

    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(Base64.getDecoder().decode(jwtConfig.getSecretKey()));
    }
}
