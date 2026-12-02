package app.skim.api.shared;

import java.util.List;
import java.util.function.Function;

/** Page d'une liste (ADR 0003) : éléments, total, numéro de page à partir de 0, taille de page. */
public record PageResult<T>(List<T> items, long total, int page, int size) {

    public PageResult {
        items = List.copyOf(items);
    }

    public <R> PageResult<R> map(Function<? super T, ? extends R> mapper) {
        return new PageResult<>(items.stream().<R>map(mapper).toList(), total, page, size);
    }

    /** Découpe une liste déjà complète en page. */
    public static <T> PageResult<T> of(List<T> all, int page, int size) {
        int from = (int) Math.min((long) page * size, all.size());
        int to = Math.min(from + size, all.size());
        return new PageResult<>(all.subList(from, to), all.size(), page, size);
    }
}
