package org.example.jwt.util;

import org.example.jwt.config.security.module.jwt.issuer.JwtProvider;
import org.example.jwt.dto.jwt.Token;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class JwtProviderTest {

    private static final Logger log = LoggerFactory.getLogger(JwtProviderTest.class);
    @Autowired
    private JwtProvider jwtProvider;

    @Test
    void getKey() throws Exception{
        // given
        Token token = jwtProvider.generateToken("minsoo", 1L);
        log.info("jwtToken: " + token);
        // when

        Thread.sleep(1000);

//        Claims claims = jwtProvider.validateToken(token);
//        log.info("Subject: "+ claims);
        // then
    }
}