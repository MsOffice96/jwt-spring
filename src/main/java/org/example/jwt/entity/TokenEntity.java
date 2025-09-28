package org.example.jwt.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Table(name = "MEMBER_TOKEN")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class TokenEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

//    @ManyToOne (TokenEntity(many) -> MemberEntity(one))
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MEMBER_ID")
    private MemberEntity memberEntity;

    @Column(name = "TOKEN_CREATED_AT")
    private Date tokenCreatedAt = new Date();

    @Column(name = "TOKEN_DELETE_AT")
    private Date tokenDeletedAt;

    @Column(name = "ACCESS_TOKEN")
    private String accessToken;

    @Column(name = "ACCESS_TOKEN_EXPIRED_AT")
    private Date accessTokenExpiredAt;

    @Column(name = "REFRESH_TOKEN")
    private String refreshToken;

    @Column(name = "REFRESH_TOKEN_EXPIRED_AT")
    private Date refreshTokenExpiredAt;

    public TokenEntity(MemberEntity memberEntity, String accessToken, Date accessTokenExpiredAt, String refreshToken, Date refreshTokenExpiredAt) {
        this.memberEntity = memberEntity;
        this.accessToken = accessToken;
        this.accessTokenExpiredAt = accessTokenExpiredAt;
        this.refreshToken = refreshToken;
        this.refreshTokenExpiredAt = refreshTokenExpiredAt;
    }

    public void markAsDeleted(Date deletedDate){
        this.tokenDeletedAt = deletedDate;
    }
}
