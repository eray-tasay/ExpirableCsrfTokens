package com.eraytasay.db.repository;

import com.eraytasay.db.entity.ExpirableToken;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IExpirableTokenRepository extends CrudRepository<ExpirableToken, Integer> {
    Optional<ExpirableToken> findExpirableTokenByToken(String token);

    @Query(value = "SELECT * FROM find_non_expired_token_by_token(:token)", nativeQuery = true)
    Optional<ExpirableToken> findNonExpiredTokenByToken(@Param("token") String token);

    @Procedure(procedureName = "delete_expired_tokens")
    @Transactional
    void deleteAllExpiredTokens();
}
