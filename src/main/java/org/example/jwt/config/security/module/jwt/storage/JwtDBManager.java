package org.example.jwt.config.security.module.jwt.storage;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.jwt.dto.jwt.Token;
import org.example.jwt.entity.MemberEntity;
import org.example.jwt.entity.TokenEntity;
import org.example.jwt.error.code.JwtErrorCode;
import org.example.jwt.error.exception.jwt.JwtCustomException;
import org.example.jwt.repository.TokenRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.Optional;

/**
 * class responsibility: only save, delete token
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class JwtDBManager {
    private final TokenRepository tokenRepository;

    @Transactional
    public TokenEntity saveToken(MemberEntity memberEntity, Token token){
        Token.TokenDetail accessToken = token.getAccessToken();
        Token.TokenDetail refreshToken = token.getRefreshToken();
        TokenEntity tokenEntity = new TokenEntity(memberEntity,
                accessToken.getToken(), accessToken.getExpired(),
                refreshToken.getToken(), refreshToken.getExpired());
        return tokenRepository.save(tokenEntity);
    }

    /**
     * find Active Token(deleted is not null) before validate token
     * @param memberPk
     * @return
     */
    @Transactional
    public Optional<TokenEntity> findActiveTokenByMemberPk(Long memberPk) {
        return tokenRepository.findActiveTokensByMemberPk(memberPk);
    }

    @Transactional
    public void deleteActiveToken(Long tokenId){
        TokenEntity tokenEntity = tokenRepository.findById(tokenId)
                .orElseThrow(RuntimeException::new);
        tokenEntity.markAsDeleted(new Date());
    }

    // todo do not return entity
    @Transactional
    public TokenEntity findByRefreshToken(String refreshTokenReq) {
        TokenEntity tokenEntity = tokenRepository.findByRefreshToken(refreshTokenReq)
                .orElseThrow(() -> new JwtCustomException(JwtErrorCode.NOT_EXIST_TOKEN));
        if (tokenEntity.getTokenDeletedAt() != null){
            throw new JwtCustomException(JwtErrorCode.REVOKED_TOKEN);
        }
        return tokenEntity;
    }

    // todo do not return entity
    @Transactional
    public TokenEntity findByAccessToken(String accessToken){
        TokenEntity tokenEntity = tokenRepository.findByAccessToken(accessToken)
                .orElseThrow(() -> new JwtCustomException(JwtErrorCode.NOT_EXIST_TOKEN));

        if (tokenEntity.getTokenDeletedAt() != null){
            throw new JwtCustomException(JwtErrorCode.REVOKED_TOKEN);
        }
        return tokenEntity;
    }


}
