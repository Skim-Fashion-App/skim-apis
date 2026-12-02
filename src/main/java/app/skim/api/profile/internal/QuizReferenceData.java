package app.skim.api.profile.internal;

import app.skim.contract.model.Outfit;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

/** Données de référence du quiz (tenues, marques suggérées), communes à tous les environnements. */
@Repository
class QuizReferenceData {

    private final JdbcClient jdbc;

    QuizReferenceData(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    List<Outfit> outfits() {
        return jdbc.sql("select id, image_url from quiz_outfit order by position")
                .query((rs, n) -> new Outfit(rs.getString(1), rs.getString(2)))
                .list();
    }

    Set<String> outfitIds() {
        return outfits().stream().map(Outfit::getId).collect(Collectors.toSet());
    }

    List<String> brandSuggestions() {
        return jdbc.sql("select name from brand_suggestion order by position").query(String.class).list();
    }
}
