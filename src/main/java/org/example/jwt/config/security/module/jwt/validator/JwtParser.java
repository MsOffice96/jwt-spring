package org.example.jwt.config.security.module.jwt.validator;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.jwt.config.security.property.JwtConfig;
import org.example.jwt.error.code.JwtErrorCode;
import org.example.jwt.error.exception.jwt.JwtCustomException;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Base64;

@Component
@RequiredArgsConstructor
@Slf4j
public class JwtParser {
    private final JwtConfig jwtConfig;

    public Claims parseToken(String token){
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(getKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        }catch (io.jsonwebtoken.ExpiredJwtException e){
            throw new JwtCustomException(JwtErrorCode.EXPIRED_TOKEN);
        }catch (io.jsonwebtoken.SignatureException e){
            throw new JwtCustomException(JwtErrorCode.INVALID_SIGNATURE);
        }catch (io.jsonwebtoken.UnsupportedJwtException e){
            throw new JwtCustomException(JwtErrorCode.UNSUPPORTED_FORMAT);
        }catch (io.jsonwebtoken.MalformedJwtException e){
            throw new JwtCustomException(JwtErrorCode.MALFORMED_FORMAT);
        }catch (Exception e){ // unexpected exception
            throw new JwtCustomException(JwtErrorCode.INVALID_JWT);
        }
    }

    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(Base64.getDecoder().decode(jwtConfig.getSecretKey()));
    }
}
