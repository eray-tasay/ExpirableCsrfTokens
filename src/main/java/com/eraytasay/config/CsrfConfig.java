package com.eraytasay.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;
import org.springframework.security.web.csrf.CsrfTokenRequestHandler;

@Configuration
public class CsrfConfig {
    @Bean
    public CsrfTokenRequestHandler csrfTokenRequestHandler()
    {
        return new CsrfTokenRequestAttributeHandler();
    }
}
