package app.skim.api.identity.internal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;

/** Identité externe rattachée à un compte (ADR 0008). Seul Google est pris en charge. */
@Entity
@Table(name = "oauth_identity")
class OAuthIdentityEntity {

    static final String GOOGLE = "GOOGLE";

    @Id
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(nullable = false)
    private String provider;

    @Column(nullable = false)
    private String subject;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected OAuthIdentityEntity() {}

    OAuthIdentityEntity(UUID userId, String provider, String subject, Instant now) {
        this.id = UUID.randomUUID();
        this.userId = userId;
        this.provider = provider;
        this.subject = subject;
        this.createdAt = now;
    }

    UUID userId() {
        return userId;
    }
}
