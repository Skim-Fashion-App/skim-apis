package app.skim.api.occasions.internal;

import app.skim.api.occasions.PendingOccasions;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class PendingOccasionsService implements PendingOccasions {

    private final JdbcClient jdbc;

    PendingOccasionsService(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Pending> pending() {
        return jdbc.sql("select id, subscriber_id, occasion_date from occasion_request where answered_at is null order by occasion_date, id")
                .query((rs, n) -> new Pending(rs.getObject("id", UUID.class), rs.getObject("subscriber_id", UUID.class),
                        rs.getObject("occasion_date", LocalDate.class)))
                .list();
    }
}
