package app.skim.api.shared;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import app.skim.api.shared.AttemptLimiter.Limit;
import app.skim.api.support.IntegrationTest;
import app.skim.contract.model.ErrorCode;
import java.time.Duration;
import java.util.UUID;
import javax.sql.DataSource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.simple.JdbcClient;

/** Limitation des tentatives partagée en base (ADR 0028) : deux instances de l'API voient les mêmes compteurs. */
class AttemptLimiterIT extends IntegrationTest {

    private static final Limit TWO_PER_HOUR = new Limit(2, Duration.ofHours(1));

    @Autowired
    private DataSource dataSource;

    @Autowired
    private JdbcClient jdbc;

    @Test
    void attemptsCountedByOneInstanceLimitTheOther() {
        AttemptLimiter first = new AttemptLimiter(dataSource);
        AttemptLimiter second = new AttemptLimiter(dataSource);
        String key = "sign-in:email:" + UUID.randomUUID() + "@example.com";

        first.consume(key, TWO_PER_HOUR);
        second.recordFailure(key, TWO_PER_HOUR);

        assertThatThrownBy(() -> second.check(key, TWO_PER_HOUR))
                .isInstanceOfSatisfying(SkimException.class, e -> assertThat(e.code()).isEqualTo(ErrorCode.TOO_MANY_ATTEMPTS));
        assertThatThrownBy(() -> first.consume(key, TWO_PER_HOUR)).isInstanceOf(SkimException.class);
        // Une autre clé n'est pas touchée.
        first.consume(key + "x", TWO_PER_HOUR);
    }

    @Test
    void theKeyIsNotStoredInClear() {
        String email = UUID.randomUUID() + "@example.com";
        new AttemptLimiter(dataSource).consume("sign-in:email:" + email, TWO_PER_HOUR);

        assertThat(jdbc.sql("select count(*) from attempt_bucket where id like ?").param("%" + email + "%")
                .query(Long.class).single()).isZero();
    }

    @Test
    void expiredCountersArePurged() {
        AttemptLimiter limiter = new AttemptLimiter(dataSource);
        limiter.consume("sign-up:ip:" + UUID.randomUUID(), TWO_PER_HOUR);
        jdbc.sql("insert into attempt_bucket (id, state, expires_at) values (?, null, 0)").param("expired-" + UUID.randomUUID()).update();

        limiter.purgeExpired();

        assertThat(jdbc.sql("select count(*) from attempt_bucket where expires_at < ?").param(System.currentTimeMillis())
                .query(Long.class).single()).isZero();
        assertThat(jdbc.sql("select count(*) from attempt_bucket").query(Long.class).single()).isPositive();
    }
}
