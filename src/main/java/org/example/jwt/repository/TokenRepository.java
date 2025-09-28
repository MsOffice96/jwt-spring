package org.example.jwt.repository;

import org.example.jwt.entity.TokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TokenRepository extends JpaRepository<TokenEntity, Long> {
    @Query("select mte from TokenEntity mte " +
            "where mte.memberEntity.id =:memberPk " +
            "and mte.tokenDeletedAt is null " +
            "order by mte.id desc ")
    Optional<TokenEntity> findActiveTokensByMemberPk(@Param("memberPk") Long memberPk);

    @Query("select mte from TokenEntity mte " +
            "left join fetch mte.memberEntity " +
            "where mte.refreshToken = :refreshToken ")
    Optional<TokenEntity> findByRefreshToken(@Param("refreshToken") String refreshToken);

    @Query("select mte from TokenEntity mte " +
            "where mte.accessToken = :accessToken ")
    Optional<TokenEntity> findByAccessToken(@Param("accessToken") String accessToken);
}
