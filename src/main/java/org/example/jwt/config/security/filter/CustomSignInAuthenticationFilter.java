package org.example.jwt.config.security.filter;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletInputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.example.jwt.dto.sign.SignIn;
import org.example.jwt.entity.MemberEntity;
import org.example.jwt.error.code.SignErrorCode;
import org.example.jwt.error.exception.sign.SignException;
import org.example.jwt.repository.MemberRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import java.io.IOException;

@Slf4j
public class CustomSignInAuthenticationFilter extends UsernamePasswordAuthenticationFilter {
    private final MemberRepository memberRepository;

    public CustomSignInAuthenticationFilter(AuthenticationManager authenticationManager,
                                            AuthenticationSuccessHandler authenticationSuccessHandler,
                                            AuthenticationFailureHandler authenticationFailureHandler,
                                            MemberRepository memberRepository) {
        super(authenticationManager);
        super.setAuthenticationSuccessHandler(authenticationSuccessHandler);
        super.setAuthenticationFailureHandler(authenticationFailureHandler);
        this.memberRepository = memberRepository;
    }

    /*
        UsernamePasswordAuthenticationToken(Object principal, Object credentials, Collection<? extends GrantedAuthority> authorities)
        principal     -> 사용자를 식별하는 객체 -> username(String) 또는 UserDetails(Interface)를 구현한 객체
        credentials   -> 사용자의 인증 정보    -> password(String) 또는 Object
        authorization -> 사용자 권한          -> SimpleGrantedAuthority("USER")
    */
    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException {
        log.info("CustomLoginAuthenticationFilter attemptAuthentication: ");
        ServletInputStream servletInputStream = getServletInputStream(request);
        SignIn signIn = readInputStream(servletInputStream, SignIn.class);

        MemberEntity memberEntity = memberRepository.findByLoginId(signIn.getUserId())
                .orElseThrow(()-> new UsernameNotFoundException("invalid id"));

        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken =
                new UsernamePasswordAuthenticationToken(memberEntity, signIn.getUserPassword(), null);

        return this.getAuthenticationManager().authenticate(usernamePasswordAuthenticationToken);
    }

    private ServletInputStream getServletInputStream(HttpServletRequest httpServletRequest){
        try {
            return httpServletRequest.getInputStream();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private <T> T readInputStream(ServletInputStream servletInputStream, Class<T> type){
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            return objectMapper.readValue(servletInputStream, type);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}