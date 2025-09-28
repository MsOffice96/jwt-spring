package org.example.jwt.config.security.filter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.example.jwt.config.security.filter.matcher.JwtSkipMatcher;
import org.example.jwt.config.security.module.jwt.extractor.JwtHeaderExtractor;
import org.example.jwt.config.security.module.jwt.issuer.JwtTokenType;
import org.example.jwt.config.security.module.jwt.storage.JwtDBManager;
import org.example.jwt.config.security.module.jwt.validator.JwtParser;
import org.example.jwt.config.security.module.jwt.validator.JwtValidator;
import org.example.jwt.config.security.service.CustomUserDetailsService;
import org.example.jwt.entity.TokenEntity;
import org.example.jwt.error.code.JwtErrorCode;
import org.example.jwt.error.exception.jwt.JwtCustomException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Slf4j
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtHeaderExtractor jwtHeaderExtractor;
    private final JwtValidator jwtValidator;
    private final JwtParser jwtParser;
    private final CustomUserDetailsService customUserDetailsService;
    private final JwtSkipMatcher jwtSkipMatcher;
    private final JwtDBManager jwtDBManager;

    public JwtAuthenticationFilter(JwtHeaderExtractor jwtHeaderExtractor,
                                   JwtValidator jwtValidator,
                                   CustomUserDetailsService customUserDetailsService,
                                   JwtParser jwtParser,
                                   JwtSkipMatcher jwtSkipMatcher,
                                   JwtDBManager jwtDBManager) {
        this.jwtHeaderExtractor = jwtHeaderExtractor;
        this.jwtValidator = jwtValidator;
        this.customUserDetailsService = customUserDetailsService;
        this.jwtParser = jwtParser;
        this.jwtSkipMatcher = jwtSkipMatcher;
        this.jwtDBManager = jwtDBManager;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        log.info("Overrider should Not Filter");
        return jwtSkipMatcher.shouldSkip(request);
    }

    // todo change db (mariadb -> redis )
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        log.info("JwtAuthentication Filter");

        try {
            // extract accessToken from header
            String accessToken = jwtHeaderExtractor.extractTokenFromHeader(request);

            // 이미 로그아웃된 accessToken 인지 확인 (deleted At 으로 판단)
            TokenEntity tokenEntity = jwtDBManager.findByAccessToken(accessToken);

            Claims claims = jwtParser.parseToken(tokenEntity.getAccessToken());
            jwtValidator.validateToken(claims, JwtTokenType.ACCESS);

            UserDetails userDetails = customUserDetailsService.loadUserByUsername(claims.getSubject());

            UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken
                    = new UsernamePasswordAuthenticationToken(userDetails, userDetails.getPassword(), null);

            SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
        }catch (JwtCustomException e){
            throw e;
        } catch (Exception e){
            log.warn("JwtAuthentication Filter throw error : {}", e.getStackTrace());
            throw e;
        }
        filterChain.doFilter(request,response);
    }
}
