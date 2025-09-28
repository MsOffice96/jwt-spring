package org.example.jwt.config.security.module.jwt.validator;

import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.jwt.config.security.module.jwt.issuer.JwtCustomClaims;
import org.example.jwt.config.security.module.jwt.issuer.JwtTokenType;
import org.example.jwt.config.security.property.JwtConfig;
import org.example.jwt.error.code.JwtErrorCode;
import org.example.jwt.error.exception.jwt.JwtCustomException;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
@RequiredArgsConstructor
@Slf4j
public class JwtValidator {

    private final JwtConfig jwtConfig;

//    // accessToken, refreshToken
//    public Claims validateToken(String token, JwtTokenType expectedTokenType){
//        // Signature validation
//        Claims claims = Jwts.parserBuilder()
//                .setSigningKey(getKey())
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//
//        validateIssuer(claims);
//        validateExpired(claims);
//        validateTokenType(claims,expectedTokenType);
//
//        return claims;
//    }
//
//    private SecretKey getKey() {
//        return Keys.hmacShaKeyFor(Base64.getDecoder().decode(jwtConfig.getSecretKey()));
//    }
    public void validateToken(Claims c, JwtTokenType jwtTokenType){
        validateIssuer(c);
        validateExpired(c);
        validateTokenType(c, jwtTokenType);
    }

    public enum ValidationType{
        ISSUER,
        EXPIRED,
        TOKEN_TYPE
    }

    private void validateIssuer(Claims claims){
        if (!claims.getIssuer().equals(jwtConfig.getIssuer())){
            throw new JwtCustomException(JwtErrorCode.INVALID_ISSUER);
        }
    }

    private void validateExpired(Claims claims){
        if (claims.getExpiration().before(new Date())){
            throw new JwtCustomException(JwtErrorCode.EXPIRED_TOKEN);
        }
    }

    private void validateTokenType(Claims claims, JwtTokenType expectedTokenType){
        JwtTokenType reqTokenType = JwtTokenType.fromClaimValue((String) claims.get(JwtCustomClaims.TOKEN_TYPE));
        if (!expectedTokenType.equals(reqTokenType)){
            throw new JwtCustomException(JwtErrorCode.INVALID_TYPE);
        }
    }
}
