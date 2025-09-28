package org.example.jwt.config.security;

import org.example.jwt.config.security.filter.JwtAuthenticationFilter;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SecurityConfigTest {

    @Autowired
    private SecurityConfig securityConfig;

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Test
    void beanTest() throws Exception{
        // given
//        JwtAuthenticationFilter jwtAuthenticationFilter1 = securityConfig.jwtAuthenticationFilter();
        // when

        // then
    }

}