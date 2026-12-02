package app.skim.api.profile.internal;

import app.skim.contract.model.ShippingAddress;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Optional;
import java.util.UUID;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
class ShippingAddressStore {

    private final JdbcClient jdbc;

    ShippingAddressStore(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    Optional<ShippingAddress> find(UUID userId) {
        return jdbc.sql("select full_name, line1, line2, postal_code, city from shipping_address where user_id = ?")
                .param(userId)
                .query((rs, n) -> new ShippingAddress(rs.getString(1), rs.getString(2), rs.getString(4), rs.getString(5))
                        .line2(rs.getString(3)))
                .optional();
    }

    void save(UUID userId, ShippingAddress address, Instant now) {
        jdbc.sql("""
                        insert into shipping_address (user_id, full_name, line1, line2, postal_code, city, updated_at)
                        values (:user, :fullName, :line1, :line2, :postalCode, :city, :now)
                        on conflict (user_id) do update set full_name = excluded.full_name, line1 = excluded.line1,
                            line2 = excluded.line2, postal_code = excluded.postal_code, city = excluded.city,
                            updated_at = excluded.updated_at""")
                .param("user", userId)
                .param("fullName", address.getFullName().trim())
                .param("line1", address.getLine1().trim())
                .param("line2", address.getLine2() == null || address.getLine2().isBlank() ? null : address.getLine2().trim())
                .param("postalCode", address.getPostalCode())
                .param("city", address.getCity().trim())
                .param("now", OffsetDateTime.ofInstant(now, ZoneOffset.UTC))
                .update();
    }
}
