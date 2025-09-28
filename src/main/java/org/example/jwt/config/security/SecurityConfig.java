package org.example.jwt.config.security;

import lombok.RequiredArgsConstructor;
import org.example.jwt.config.security.filter.CustomSignInAuthenticationFilter;
import org.example.jwt.config.security.filter.JwtAuthenticationFilter;
import org.example.jwt.config.security.filter.handler.CustomAuthenticationFailureHandler;
import org.example.jwt.config.security.filter.handler.CustomAuthenticationSuccessHandler;
import org.example.jwt.config.security.filter.JwtExceptionFilter;
import org.example.jwt.config.security.service.CustomUserDetailsService;
import org.example.jwt.repository.MemberRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final JwtExceptionFilter jwtExceptionFilter;
    private final CustomUserDetailsService customUserDetailsService;
    private final CustomAuthenticationSuccessHandler customAuthenticationSuccessHandler;
    private final MemberRepository memberRepository;

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider(){
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
        daoAuthenticationProvider.setUserDetailsService(customUserDetailsService);
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
        return daoAuthenticationProvider;
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    public CustomSignInAuthenticationFilter customLoginAuthenticationFilter(AuthenticationManager authenticationManager){
        CustomSignInAuthenticationFilter customSignInAuthenticationFilter =
                new CustomSignInAuthenticationFilter(
                        authenticationManager,
                        customAuthenticationSuccessHandler,
                        new CustomAuthenticationFailureHandler(),
                        memberRepository
                );
        customSignInAuthenticationFilter.setRequiresAuthenticationRequestMatcher(
                new AntPathRequestMatcher("/v1/auth/sign/in","POST")
        );
        return customSignInAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .httpBasic(AbstractHttpConfigurer::disable)
//                .cors(null) // todo cors setting
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(requests -> requests
                        .requestMatchers("/v1/auth/sign/up","/v1/auth/token/refresh").permitAll() // 회원가입 path
                        .anyRequest().authenticated()
                )
                // customLoginAuthenticationFilter -> "/v1/auth/sign/in"
                .addFilterBefore(customLoginAuthenticationFilter(authenticationManager(http.getSharedObject(AuthenticationConfiguration.class))),
                        UsernamePasswordAuthenticationFilter.class) // 로그인 path
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(jwtExceptionFilter, JwtAuthenticationFilter.class);

        return http.build();
    }

}
