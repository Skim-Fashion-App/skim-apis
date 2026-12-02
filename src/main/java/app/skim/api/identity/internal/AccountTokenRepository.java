package app.skim.api.identity.internal;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

interface AccountTokenRepository extends JpaRepository<AccountTokenEntity, UUID> {

    Optional<AccountTokenEntity> findByTokenHash(String tokenHash);

    /** Invalide les jetons encore utilisables d'un compte (nouvelle demande, ou jeton consommé). */
    @Modifying
    @Query("update AccountTokenEntity t set t.usedAt = :now where t.userId = :userId and t.usedAt is null")
    int invalidateAll(UUID userId, Instant now);
}
