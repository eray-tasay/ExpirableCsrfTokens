package com.eraytasay.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestHandler;

@Configuration
public class SecurityConfig {
    private final CsrfTokenRepository m_csrfTokenRepository;
    private final CsrfTokenRequestHandler m_tokenRequestHandler;

    public SecurityConfig(CsrfTokenRepository csrfTokenRepository, CsrfTokenRequestHandler tokenRequestHandler)
    {
        m_csrfTokenRepository = csrfTokenRepository;
        m_tokenRequestHandler = tokenRequestHandler;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception
    {
        httpSecurity.httpBasic(Customizer.withDefaults());

        httpSecurity.authorizeHttpRequests(c -> c
                .anyRequest().permitAll()
        );

        httpSecurity.csrf(c -> c
                .csrfTokenRepository(m_csrfTokenRepository)
                .csrfTokenRequestHandler(m_tokenRequestHandler)
        );

        return httpSecurity.build();
    }
}
