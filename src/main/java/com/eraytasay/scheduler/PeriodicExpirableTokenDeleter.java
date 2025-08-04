package com.eraytasay.scheduler;

import com.eraytasay.db.repository.IExpirableTokenRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Component
public class PeriodicExpirableTokenDeleter {
    private static final Logger LOG = Logger.getLogger(PeriodicExpirableTokenDeleter.class.getName());
    private static final int FIXED_DELAY = 60_000;

    private final IExpirableTokenRepository m_expirableTokenRepository;

    public PeriodicExpirableTokenDeleter(IExpirableTokenRepository expirableTokenRepository)
    {
        m_expirableTokenRepository = expirableTokenRepository;
    }

    @Scheduled(fixedDelay = FIXED_DELAY)
    public void deleteAllExpiredTokens()
    {
        m_expirableTokenRepository.deleteAllExpiredTokens();
        LOG.info("Expired tokens are deleted");
    }
}
