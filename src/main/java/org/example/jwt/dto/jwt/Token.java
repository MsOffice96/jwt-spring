package org.example.jwt.dto.jwt;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.example.jwt.entity.TokenEntity;

import java.util.Date;

@Getter
public class Token {
    private TokenDetail accessToken;
    private TokenDetail refreshToken;

    public Token(TokenDetail accessToken, TokenDetail refreshToken) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
    }

    public Token(TokenEntity tokenEntity){
        this.accessToken = new TokenDetail(tokenEntity.getAccessToken(), tokenEntity.getAccessTokenExpiredAt());
        this.refreshToken = new TokenDetail(tokenEntity.getRefreshToken(), tokenEntity.getRefreshTokenExpiredAt());
    }

    @Getter
    public static class TokenDetail{
        private String token;
        private Date expired;

        public TokenDetail(String token, Date expired) {
            this.token = token;
            this.expired = expired;
        }
    }
}
