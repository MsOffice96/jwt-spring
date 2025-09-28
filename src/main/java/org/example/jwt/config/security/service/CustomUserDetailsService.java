package org.example.jwt.config.security.service;

import lombok.RequiredArgsConstructor;
import org.example.jwt.error.code.SignErrorCode;
import org.example.jwt.error.exception.sign.SignException;
import org.example.jwt.repository.MemberRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final MemberRepository memberRepository;

    /**
     *
     * @param loginId
     * @return
     * @throws UsernameNotFoundException
     */
    @Override
    @Transactional
    public UserDetails loadUserByUsername(String loginId) throws UsernameNotFoundException {
        return memberRepository.findByLoginId(loginId)
                .orElseThrow(()->new SignException(SignErrorCode.USER_NOT_FOUND));
    }

    /*
    CustomSigInAuthenticationFilter 의 attemptAuthentication 에서
    AuthenticationManger.authenticate()
     */
//    @Override
//    @Transactional
//    public UserDetails loadUserByUsername(String loginId) throws UsernameNotFoundException {
//        return memberRepository.findByLoginId(loginId)
//                .orElseThrow(SignException::new);
//    }
}
