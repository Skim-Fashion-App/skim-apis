package app.skim.api.shared;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.time.Duration;
import java.util.Arrays;
import java.util.Map;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.CacheControl;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

/**
 * Image conservée par l'API (ADR 0021) : contrôle d'une image envoyée, et réponse qui la sert.
 * Chaque module garde ses images dans ses tables : l'accès suit les règles de la ressource qui les porte.
 */
public record StoredImage(byte[] content, String contentType) {

    /** Taille maximale d'une image envoyée. Les fronts la réduisent à 800 px (≈ 80 Kio) avant l'envoi. */
    public static final int MAX_BYTES = 2 * 1024 * 1024;

    /** Types acceptés à l'envoi, et leur signature (premiers octets). Le SVG n'est accepté que par la base. */
    private static final Map<String, byte[][]> SIGNATURES = Map.of(
            "image/jpeg", new byte[][] {{(byte) 0xFF, (byte) 0xD8, (byte) 0xFF}},
            "image/png", new byte[][] {{(byte) 0x89, 'P', 'N', 'G', '\r', '\n', 0x1A, '\n'}},
            "image/webp", new byte[][] {{'R', 'I', 'F', 'F'}, {}, {'W', 'E', 'B', 'P'}});

    /**
     * Lit une image envoyée : type accepté, taille bornée, contenu conforme au type annoncé.
     * Sinon {@code 400 INVALID_INPUT} sur le champ {@code image}.
     */
    public static StoredImage fromUpload(InputStream body, String declaredType) {
        String type = declaredType == null ? "" : MediaType.parseMediaType(declaredType).getType() + "/"
                + MediaType.parseMediaType(declaredType).getSubtype();
        if (!SIGNATURES.containsKey(type)) {
            throw SkimException.invalidField("image", "Type d'image refusé : JPEG, PNG ou WebP.");
        }
        byte[] content;
        try (body) {
            content = body.readNBytes(MAX_BYTES + 1);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        if (content.length == 0 || content.length > MAX_BYTES) {
            throw SkimException.invalidField("image", "Image vide ou de plus de 2 Mio.");
        }
        if (!matches(content, SIGNATURES.get(type))) {
            throw SkimException.invalidField("image", "Le contenu ne correspond pas au type annoncé.");
        }
        return new StoredImage(content, type);
    }

    /**
     * Réponse qui sert l'image : mise en cache sans limite (l'URL est versionnée), jamais interprétée par le
     * navigateur comme un document actif (un SVG ouvert directement ne peut exécuter aucun script).
     */
    public ResponseEntity<Resource> toResponse() {
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .cacheControl(CacheControl.maxAge(Duration.ofDays(365)).cachePrivate().immutable())
                .header("Content-Security-Policy", "sandbox; default-src 'none'; style-src 'unsafe-inline'")
                .body(new ByteArrayResource(content));
    }

    /** Signature découpée en segments consécutifs ; un segment vide saute 4 octets (taille RIFF du WebP). */
    private static boolean matches(byte[] content, byte[][] segments) {
        int offset = 0;
        for (byte[] segment : segments) {
            int length = segment.length == 0 ? 4 : segment.length;
            if (content.length < offset + length) {
                return false;
            }
            if (segment.length > 0 && !Arrays.equals(content, offset, offset + length, segment, 0, length)) {
                return false;
            }
            offset += length;
        }
        return true;
    }
}
