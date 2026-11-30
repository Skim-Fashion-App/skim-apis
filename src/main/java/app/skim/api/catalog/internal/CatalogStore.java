package app.skim.api.catalog.internal;

import app.skim.api.catalog.Availability;
import app.skim.api.catalog.CatalogFacetsResult;
import app.skim.api.catalog.Product;
import app.skim.api.catalog.ProductDraft;
import app.skim.api.catalog.ProductGender;
import app.skim.api.catalog.ProductSearch;
import app.skim.api.catalog.Retailer;
import app.skim.api.profile.Gender;
import app.skim.api.profile.StyleProfile;
import app.skim.api.shared.Category;
import app.skim.api.shared.GarmentType;
import app.skim.api.shared.PageResult;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

/**
 * Requêtes du catalogue. Le filtrage (visibilité, mots-clés, tailles) et la pagination se font en base :
 * le catalogue collecté comptera bien plus que les 60 articles de démonstration.
 */
@Repository
class CatalogStore {

    private static final String AVAILABLE_IN_PROFILE_SIZES = """
            exists (select 1 from product_variant v
                    where v.product_id = p.id and v.availability = 'AVAILABLE'
                      and v.size = any(case
                          when p.category in ('TOPS', 'DRESSES') then cast(:tops as text[])
                          when p.category in ('BOTTOMS', 'SKIRTS') then cast(:bottoms as text[])
                          when p.category = 'SHOES' then cast(:shoes as text[])
                          else array['TU'] end))""";

    private final JdbcClient jdbc;

    CatalogStore(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    /** Clause WHERE et paramètres, communs à la recherche, au comptage et aux facettes. */
    private record Where(String sql, Map<String, Object> params) {}

    private static Where where(ProductSearch search, StyleProfile profile, boolean applySizeFilter) {
        List<String> clauses = new ArrayList<>();
        Map<String, Object> params = new HashMap<>();
        clauses.add("p.category in (:visible)");
        params.put("visible", profile.visibleCategories().stream().map(Enum::name).toList());
        if (profile.gender() == Gender.FEMALE) {
            clauses.add("p.gender in ('WOMEN', 'UNISEX')");
        } else if (profile.gender() == Gender.MALE) {
            clauses.add("p.gender in ('MEN', 'UNISEX')");
        }
        if (search.category() != null) {
            clauses.add("p.category = :category");
            params.put("category", search.category().name());
        }
        if (!search.brands().isEmpty()) {
            clauses.add("lower(p.brand) in (:brands)");
            params.put("brands", search.brands().stream().map(b -> b.trim().toLowerCase(Locale.ROOT)).toList());
        }
        if (search.retailer() != null) {
            clauses.add("p.retailer = :retailer");
            params.put("retailer", search.retailer().name());
        }
        if (search.minPrice() != null) {
            clauses.add("p.price_cents >= :minPrice");
            params.put("minPrice", search.minPrice());
        }
        if (search.maxPrice() != null) {
            clauses.add("p.price_cents <= :maxPrice");
            params.put("maxPrice", search.maxPrice());
        }
        List<String> terms = search.query() == null ? List.of()
                : List.of(search.query().trim().split("\\s+")).stream().filter(t -> !t.isBlank()).toList();
        for (int i = 0; i < terms.size(); i++) {
            clauses.add("p.search_text like '%' || lower(skim_unaccent(:term" + i + ")) || '%' escape '\\'");
            params.put("term" + i, escapeLike(terms.get(i)));
        }
        addSizeParams(params, profile);
        if (applySizeFilter && profile.hasSizes() && search.sizeFilter() == ProductSearch.SizeFilter.ONLY_PROFILE_SIZES) {
            clauses.add(AVAILABLE_IN_PROFILE_SIZES);
        }
        return new Where(String.join(" and ", clauses), params);
    }

    private static void addSizeParams(Map<String, Object> params, StyleProfile profile) {
        params.put("tops", profile.topSizes().toArray(String[]::new));
        params.put("bottoms", profile.bottomSizes().toArray(String[]::new));
        params.put("shoes", profile.shoeSizes().toArray(String[]::new));
    }

    PageResult<Product> search(ProductSearch search, StyleProfile profile) {
        Where where = where(search, profile, true);
        long total = jdbc.sql("select count(*) from product p where " + where.sql())
                .params(where.params())
                .query(Long.class)
                .single();
        boolean sizesFirst = search.sort() == ProductSearch.Sort.RELEVANCE && profile.hasSizes()
                && search.sizeFilter() == ProductSearch.SizeFilter.PROFILE_SIZES_FIRST;
        String order = (sizesFirst ? AVAILABLE_IN_PROFILE_SIZES + " desc, " : "") + "p.published_at desc, p.id";
        Map<String, Object> params = new HashMap<>(where.params());
        params.put("limit", search.size());
        params.put("offset", (long) search.page() * search.size());
        List<UUID> ids = jdbc.sql("select p.id from product p where " + where.sql()
                        + " order by " + order + " limit :limit offset :offset")
                .params(params)
                .query(UUID.class)
                .list();
        Map<UUID, Product> products = load(ids);
        return new PageResult<>(ids.stream().map(products::get).toList(), total, search.page(), search.size());
    }

    CatalogFacetsResult facets(Category category, StyleProfile profile) {
        ProductSearch all = new ProductSearch(null, category, List.of(), null, null, null,
                ProductSearch.SizeFilter.PROFILE_SIZES_FIRST, ProductSearch.Sort.NEWEST, 0, 1);
        Where where = where(all, profile, false);
        List<String> brands = jdbc.sql("select distinct p.brand from product p where " + where.sql() + " order by p.brand")
                .params(where.params())
                .query(String.class)
                .list();
        int[] range = jdbc.sql("select coalesce(min(p.price_cents), 0), coalesce(max(p.price_cents), 0) from product p where "
                        + where.sql())
                .params(where.params())
                .query((rs, n) -> new int[] {rs.getInt(1), rs.getInt(2)})
                .single();
        return new CatalogFacetsResult(brands, range[0], range[1]);
    }

    boolean isVisible(UUID productId, StyleProfile profile) {
        ProductSearch any = new ProductSearch(null, null, List.of(), null, null, null,
                ProductSearch.SizeFilter.PROFILE_SIZES_FIRST, ProductSearch.Sort.NEWEST, 0, 1);
        Where where = where(any, profile, false);
        Map<String, Object> params = new HashMap<>(where.params());
        params.put("id", productId);
        return jdbc.sql("select count(*) from product p where p.id = :id and " + where.sql())
                .params(params)
                .query(Long.class)
                .single() > 0;
    }

    /** Articles complets (déclinaisons, types de pièce) ; les identifiants inconnus sont absents. */
    Map<UUID, Product> load(Collection<UUID> ids) {
        if (ids.isEmpty()) {
            return Map.of();
        }
        Map<UUID, List<Product.Variant>> variants = new HashMap<>();
        jdbc.sql("select product_id, size, availability from product_variant where product_id in (:ids) order by product_id, position")
                .param("ids", ids)
                .query((ResultSet rs) -> {
                    variants.computeIfAbsent(rs.getObject(1, UUID.class), k -> new ArrayList<>())
                            .add(new Product.Variant(rs.getString(2), Availability.valueOf(rs.getString(3))));
                });
        Map<UUID, Set<GarmentType>> garments = new HashMap<>();
        jdbc.sql("select product_id, garment_type from product_garment_type where product_id in (:ids)")
                .param("ids", ids)
                .query((ResultSet rs) -> {
                    garments.computeIfAbsent(rs.getObject(1, UUID.class), k -> new java.util.HashSet<>())
                            .add(GarmentType.valueOf(rs.getString(2)));
                });
        Map<UUID, Product> products = new LinkedHashMap<>();
        jdbc.sql("""
                        select id, retailer, brand, name, category, gender, price_cents, image_url, retailer_url,
                               try_on_eligible, published_at
                        from product where id in (:ids)""")
                .param("ids", ids)
                .query((rs, n) -> toProduct(rs, variants, garments))
                .list()
                .forEach(p -> products.put(p.id(), p));
        return products;
    }

    UUID upsert(ProductDraft draft, Instant now) {
        UUID id = jdbc.sql("""
                        insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents,
                                             image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
                        values (:id, :retailer, :ref, :brand, :name, :category, :gender, :price, :image, :url,
                                :tryOn, :published, :now, :now)
                        on conflict (retailer, external_ref) do update set brand = excluded.brand, name = excluded.name,
                            category = excluded.category, gender = excluded.gender, price_cents = excluded.price_cents,
                            image_url = excluded.image_url, retailer_url = excluded.retailer_url,
                            try_on_eligible = excluded.try_on_eligible, updated_at = excluded.updated_at
                        returning id""")
                .param("id", UUID.randomUUID())
                .param("retailer", draft.retailer().name())
                .param("ref", draft.externalRef())
                .param("brand", draft.brand())
                .param("name", draft.name())
                .param("category", draft.category().name())
                .param("gender", draft.gender().name())
                .param("price", draft.price())
                .param("image", draft.imageUrl())
                .param("url", draft.retailerUrl())
                .param("tryOn", draft.tryOnEligible())
                .param("published", OffsetDateTime.ofInstant(draft.publishedAt(), ZoneOffset.UTC))
                .param("now", OffsetDateTime.ofInstant(now, ZoneOffset.UTC))
                .query(UUID.class)
                .single();
        jdbc.sql("delete from product_variant where product_id = ?").param(id).update();
        int position = 0;
        for (Product.Variant variant : draft.variants()) {
            jdbc.sql("insert into product_variant (product_id, position, size, availability, checked_at) values (?, ?, ?, ?, ?)")
                    .params(id, position++, variant.size(), variant.availability().name(), OffsetDateTime.ofInstant(now, ZoneOffset.UTC))
                    .update();
        }
        jdbc.sql("delete from product_garment_type where product_id = ?").param(id).update();
        for (GarmentType garment : draft.garmentTypes()) {
            jdbc.sql("insert into product_garment_type (product_id, garment_type) values (?, ?)").params(id, garment.name()).update();
        }
        return id;
    }

    private static Product toProduct(ResultSet rs, Map<UUID, List<Product.Variant>> variants, Map<UUID, Set<GarmentType>> garments)
            throws SQLException {
        UUID id = rs.getObject("id", UUID.class);
        return new Product(
                id,
                Retailer.valueOf(rs.getString("retailer")),
                rs.getString("brand"),
                rs.getString("name"),
                Category.valueOf(rs.getString("category")),
                ProductGender.valueOf(rs.getString("gender")),
                garments.getOrDefault(id, Set.of()),
                rs.getInt("price_cents"),
                rs.getString("image_url"),
                rs.getString("retailer_url"),
                variants.getOrDefault(id, List.of()),
                rs.getBoolean("try_on_eligible"),
                rs.getObject("published_at", OffsetDateTime.class).toInstant());
    }

    /** Les caractères spéciaux de LIKE saisis par l'utilisateur sont cherchés littéralement. */
    static String escapeLike(String term) {
        return term.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
    }

}
