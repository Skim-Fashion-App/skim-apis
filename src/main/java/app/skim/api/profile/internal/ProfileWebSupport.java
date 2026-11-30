package app.skim.api.profile.internal;

import app.skim.contract.model.Outfit;
import app.skim.contract.model.ShippingAddress;
import java.time.Clock;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Adresse de livraison et données de référence du quiz, pour la couche web du module (jamais exposées ailleurs). */
@Service
public class ProfileWebSupport {

    private final ShippingAddressStore addresses;
    private final QuizReferenceData referenceData;
    private final Clock clock;

    ProfileWebSupport(ShippingAddressStore addresses, QuizReferenceData referenceData, Clock clock) {
        this.addresses = addresses;
        this.referenceData = referenceData;
        this.clock = clock;
    }

    @Transactional(readOnly = true)
    public Optional<ShippingAddress> shippingAddress(UUID userId) {
        return addresses.find(userId);
    }

    @Transactional
    public ShippingAddress saveShippingAddress(UUID userId, ShippingAddress address) {
        addresses.save(userId, address, clock.instant());
        return addresses.find(userId).orElseThrow();
    }

    @Transactional(readOnly = true)
    public List<Outfit> outfits() {
        return referenceData.outfits();
    }

    @Transactional(readOnly = true)
    public List<String> brandSuggestions() {
        return referenceData.brandSuggestions();
    }
}
