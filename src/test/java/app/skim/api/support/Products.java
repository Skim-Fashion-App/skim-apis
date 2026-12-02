package app.skim.api.support;

import app.skim.api.catalog.Availability;
import app.skim.api.catalog.CatalogImport;
import app.skim.api.catalog.Product;
import app.skim.api.catalog.ProductDraft;
import app.skim.api.catalog.ProductGender;
import app.skim.api.catalog.Retailer;
import app.skim.api.shared.Category;
import app.skim.api.shared.GarmentType;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Articles de test, importés par {@link CatalogImport} (le chemin de la future collecte). Chaque lot porte
 * un mot unique ({@link #token()}) dans le nom : une recherche sur ce mot ne voit que les articles du test.
 */
public final class Products {

    private static final AtomicInteger SEQUENCE = new AtomicInteger();

    private final CatalogImport catalog;
    private final String token = "tok" + UUID.randomUUID().toString().replace("-", "").substring(0, 10);

    Products(CatalogImport catalog) {
        this.catalog = catalog;
    }

    public String token() {
        return token;
    }

    public Builder product(String name) {
        return new Builder(name + " " + token);
    }

    public final class Builder {
        private final String name;
        private Retailer retailer = Retailer.ASOS;
        private String brand = "ASOS DESIGN";
        private Category category = Category.TOPS;
        private ProductGender gender = ProductGender.UNISEX;
        private Set<GarmentType> garments = Set.of();
        private int price = 2999;
        private final List<Product.Variant> variants = new ArrayList<>();
        private Instant publishedAt = Instant.now().minusSeconds(SEQUENCE.incrementAndGet());

        private Builder(String name) {
            this.name = name;
        }

        public Builder retailer(Retailer retailer) { this.retailer = retailer; return this; }
        public Builder brand(String brand) { this.brand = brand; return this; }
        public Builder category(Category category) { this.category = category; return this; }
        public Builder gender(ProductGender gender) { this.gender = gender; return this; }
        public Builder garments(GarmentType... garments) { this.garments = Set.of(garments); return this; }
        public Builder price(int cents) { this.price = cents; return this; }
        public Builder publishedAt(Instant at) { this.publishedAt = at; return this; }

        /** Tailles disponibles ; préfixe « - » : indisponible ; préfixe « ? » : inconnue (comme le catalogue des fronts). */
        public Builder sizes(String... sizes) {
            for (String s : sizes) {
                Availability availability = s.startsWith("-") ? Availability.UNAVAILABLE
                        : s.startsWith("?") ? Availability.UNKNOWN : Availability.AVAILABLE;
                variants.add(new Product.Variant(s.replaceFirst("^[-?]", ""), availability));
            }
            return this;
        }

        public UUID create() {
            if (variants.isEmpty()) {
                sizes(category == Category.ACCESSORIES ? new String[] {"TU"} : new String[] {"S", "M", "L"});
            }
            return catalog.upsert(new ProductDraft(retailer, "test-" + UUID.randomUUID(), brand, name, category, gender,
                    garments, price, "/mock/products/test.svg", "https://www.asos.com/fr/", variants,
                    Set.of(Category.TOPS, Category.BOTTOMS, Category.DRESSES, Category.SKIRTS).contains(category), publishedAt));
        }
    }
}
