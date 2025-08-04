package com.eraytasay.csrf;

import com.eraytasay.db.entity.ExpirableToken;
import com.eraytasay.db.repository.IExpirableTokenRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.security.web.csrf.CsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestHandler;
import org.springframework.security.web.csrf.DefaultCsrfToken;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class CsrfExpirableTokenRepository implements CsrfTokenRepository {
    private static final String DEFAULT_TOKEN_HEADER_NAME = "X-CSRF-TOKEN";
    private static final String DEFAULT_TOKEN_PARAMETER_NAME = "_csrf";

    private final IExpirableTokenRepository m_expirableTokenRepository;
    private final CsrfTokenRequestHandler m_csrfTokenRequestHandler;

    public CsrfExpirableTokenRepository(IExpirableTokenRepository expirableTokenRepository, CsrfTokenRequestHandler csrfTokenRequestHandler)
    {
        m_expirableTokenRepository = expirableTokenRepository;
        m_csrfTokenRequestHandler = csrfTokenRequestHandler;
    }

    @Override
    public CsrfToken generateToken(HttpServletRequest request)
    {
        return createCsrfToken(UUID.randomUUID().toString());
    }

    @Override
    public void saveToken(CsrfToken token, HttpServletRequest request, HttpServletResponse response)
    {
        var optToken = m_expirableTokenRepository.findExpirableTokenByToken(token.getToken());

        if (optToken.isPresent()) {
            var oldToken = optToken.get();

            oldToken.creationDateTime = LocalDateTime.now();
            m_expirableTokenRepository.save(oldToken);
        }
        else {
            var newToken = new ExpirableToken();

            newToken.token = token.getToken();
            m_expirableTokenRepository.save(newToken);
        }
    }

    @Override
    public CsrfToken loadToken(HttpServletRequest request)
    {
        // Token value is not available yet, so argument x is passed. It is not important because it will not be used anyway.
        var submittedToken = m_csrfTokenRequestHandler.resolveCsrfTokenValue(request, createCsrfToken("x"));
        var persistedTokenOpt = m_expirableTokenRepository.findNonExpiredTokenByToken(submittedToken);

        return persistedTokenOpt.map(t -> createCsrfToken(t.token)).orElse(null);
    }

    private CsrfToken createCsrfToken(String token)
    {
        return new DefaultCsrfToken(DEFAULT_TOKEN_HEADER_NAME, DEFAULT_TOKEN_PARAMETER_NAME, token);
    }
}
