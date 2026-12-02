package app.skim.api.identity;

import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.gen.RSAKeyGenerator;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import tools.jackson.databind.json.JsonMapper;

/**
 * Faux fournisseur OpenID Connect « Google » pour les tests : points d'accès token, jwks et userinfo,
 * jetons d'identité signés avec une clé RSA générée au démarrage. Aucun appel réel à Google.
 */
final class FakeOidcProvider {

    static final String ISSUER = "https://accounts.google.com";
    static final String CLIENT_ID = "skim-test-client";

    /** Identité que le fournisseur renverra au prochain échange de code. */
    record Identity(String subject, String email, boolean emailVerified, String givenName) {}

    private static final JsonMapper JSON = JsonMapper.builder().build();

    private final HttpServer server;
    private final RSAKey key;
    private final List<String> tokenRequests = new CopyOnWriteArrayList<>();
    private volatile Identity next;
    private volatile String nonce;

    FakeOidcProvider() {
        try {
            key = new RSAKeyGenerator(2048).keyID("test-key").generate();
            server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
        server.createContext("/token", this::token);
        server.createContext("/jwks", exchange -> respond(exchange, new JWKSet(key.toPublicJWK()).toString()));
        server.createContext("/userinfo", this::userInfo);
        server.start();
    }

    String baseUrl() {
        return "http://127.0.0.1:" + server.getAddress().getPort();
    }

    /** Prépare la réponse au prochain échange de code, pour le {@code nonce} de la demande d'autorisation. */
    void willAuthenticate(Identity identity, String nonce) {
        this.next = identity;
        this.nonce = nonce;
    }

    List<String> tokenRequests() {
        return tokenRequests;
    }

    private void token(HttpExchange exchange) throws IOException {
        tokenRequests.add(new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
        Identity identity = next;
        Instant now = Instant.now();
        JWTClaimsSet.Builder claims = new JWTClaimsSet.Builder()
                .issuer(ISSUER)
                .audience(CLIENT_ID)
                .subject(identity.subject())
                .issueTime(Date.from(now))
                .expirationTime(Date.from(now.plusSeconds(300)))
                .claim("nonce", nonce)
                .claim("email", identity.email())
                .claim("email_verified", identity.emailVerified())
                .claim("given_name", identity.givenName());
        try {
            SignedJWT idToken = new SignedJWT(new JWSHeader.Builder(JWSAlgorithm.RS256).keyID(key.getKeyID()).build(), claims.build());
            idToken.sign(new RSASSASigner(key));
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("access_token", "fake-access-token");
            body.put("token_type", "Bearer");
            body.put("expires_in", 300);
            body.put("scope", "openid profile email");
            body.put("id_token", idToken.serialize());
            respond(exchange, JSON.writeValueAsString(body));
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    private void userInfo(HttpExchange exchange) throws IOException {
        Identity identity = next;
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("sub", identity.subject());
        body.put("email", identity.email());
        body.put("email_verified", identity.emailVerified());
        body.put("given_name", identity.givenName());
        respond(exchange, JSON.writeValueAsString(body));
    }

    private static void respond(HttpExchange exchange, String json) {
        try (exchange) {
            byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, bytes.length);
            exchange.getResponseBody().write(bytes);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
