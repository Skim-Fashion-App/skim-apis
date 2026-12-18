package app.skim.api.support;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.HttpCookie;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import tools.jackson.databind.json.JsonMapper;

/**
 * Client HTTP de test qui se comporte comme un navigateur : il conserve ses cookies (session, CSRF)
 * et renvoie le jeton CSRF dans l'en-tête {@code X-XSRF-TOKEN} sur les requêtes d'écriture.
 * Chaque réponse est validée contre le contrat, sauf appel explicite à {@link Call#outsideContract()}.
 */
public final class ApiClient {

    private static final JsonMapper JSON = JsonMapper.builder().build();

    private final String baseUrl;
    private final CookieManager cookies = new CookieManager(null, CookiePolicy.ACCEPT_ALL);
    private final HttpClient http;
    private String clientIp = randomIp();

    ApiClient(String baseUrl) {
        this.baseUrl = baseUrl;
        this.http = HttpClient.newBuilder()
                .cookieHandler(cookies)
                .followRedirects(HttpClient.Redirect.NEVER)
                .connectTimeout(Duration.ofSeconds(5))
                .build();
    }

    /**
     * Adresse IP vue par l'API (transmise par {@code X-Forwarded-For}, que Tomcat accepte du proxy local).
     * Chaque client a la sienne par défaut, pour que les limites par IP d'un test n'affectent pas les autres.
     */
    public ApiClient fromIp(String ip) {
        this.clientIp = ip;
        return this;
    }

    public String ip() {
        return clientIp;
    }

    /** Ajoute un cookie, par exemple pour rejouer un identifiant de session dérobé. */
    public ApiClient withCookie(String name, String value) {
        HttpCookie cookie = new HttpCookie(name, value);
        cookie.setPath("/");
        cookie.setVersion(0);
        cookies.getCookieStore().add(URI.create(baseUrl), cookie);
        return this;
    }

    public Call get(String path) {
        return new Call("GET", path);
    }

    public Call post(String path) {
        return new Call("POST", path);
    }

    public Call put(String path) {
        return new Call("PUT", path);
    }

    public Call delete(String path) {
        return new Call("DELETE", path);
    }

    public Call options(String path) {
        return new Call("OPTIONS", path).outsideContract();
    }

    public Optional<String> cookie(String name) {
        return cookies.getCookieStore().getCookies().stream()
                .filter(c -> c.getName().equals(name))
                .map(HttpCookie::getValue)
                .findFirst();
    }

    private static String randomIp() {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        return "198.51." + random.nextInt(0, 256) + "." + random.nextInt(1, 255);
    }

    /** Requête en cours de construction. */
    public final class Call {
        private final String method;
        private final String path;
        private final Map<String, String> headers = new LinkedHashMap<>();
        private String body;
        private byte[] bytes;
        private boolean csrf = true;
        private boolean checkContract = true;

        private Call(String method, String path) {
            this.method = method;
            this.path = path;
        }

        public Call json(Object payload) {
            this.body = payload instanceof String s ? s : JSON.writeValueAsString(payload);
            headers.put("Content-Type", "application/json");
            return this;
        }

        /** Corps binaire (image envoyée), avec son type. */
        public Call bytes(byte[] content, String contentType) {
            this.bytes = content;
            headers.put("Content-Type", contentType);
            return this;
        }

        public Call header(String name, String value) {
            headers.put(name, value);
            return this;
        }

        /** N'envoie pas le jeton CSRF (pour tester le refus). */
        public Call withoutCsrf() {
            this.csrf = false;
            return this;
        }

        /** Route hors contrat (actuator, préflight CORS, route inconnue) : pas de validation. */
        public Call outsideContract() {
            this.checkContract = false;
            return this;
        }

        public ApiResponse send() {
            HttpResponse<byte[]> response = exchange();
            ApiResponse result = new ApiResponse(response.statusCode(), response.headers().map(),
                    new String(response.body(), java.nio.charset.StandardCharsets.UTF_8));
            if (checkContract) {
                ContractValidator.assertConforms(method, path, result);
            }
            return result;
        }

        /** Réponse binaire (image), confrontée au contrat comme les autres (une erreur reste un Problem Details). */
        public BinaryResponse sendForBytes() {
            HttpResponse<byte[]> response = exchange();
            BinaryResponse result = new BinaryResponse(response.statusCode(), response.headers().map(), response.body());
            if (checkContract) {
                ContractValidator.assertConforms(method, path, new ApiResponse(result.status(), result.headers(),
                        new String(result.body(), java.nio.charset.StandardCharsets.ISO_8859_1)));
            }
            return result;
        }

        private HttpResponse<byte[]> exchange() {
            HttpRequest.Builder request = HttpRequest.newBuilder(URI.create(baseUrl + path))
                    .timeout(Duration.ofSeconds(30))
                    .method(method, bytes != null
                            ? HttpRequest.BodyPublishers.ofByteArray(bytes)
                            : body == null
                            ? HttpRequest.BodyPublishers.noBody()
                            : HttpRequest.BodyPublishers.ofString(body));
            headers.putIfAbsent("Accept", "application/json, application/problem+json");
            headers.putIfAbsent("X-Forwarded-For", clientIp);
            boolean write = !(method.equals("GET") || method.equals("HEAD") || method.equals("OPTIONS"));
            if (write && csrf) {
                cookie("XSRF-TOKEN").ifPresent(token -> headers.put("X-XSRF-TOKEN", token));
            }
            headers.forEach(request::header);
            try {
                return http.send(request.build(), HttpResponse.BodyHandlers.ofByteArray());
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }
}
