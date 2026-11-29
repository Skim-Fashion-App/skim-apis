package app.skim.api.identity.internal;

import app.skim.api.identity.UserRole;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

interface AccountRepository extends JpaRepository<AccountEntity, UUID> {

    /** L'e-mail est toujours stocké normalisé (minuscules, sans espaces) : voir {@link EmailAddresses}. */
    Optional<AccountEntity> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByRole(UserRole role);
}
