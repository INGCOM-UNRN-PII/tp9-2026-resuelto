package ar.unrn.secuencias.filtrators;

import ar.unrn.secuencias.interfaces.Filtrator;
import java.util.Objects;
import java.util.function.Function;

/**
 * Un Filtrator que evalúa si un valor extraído de un elemento es igual a un valor dado.
 *
 * @param <T> El tipo del elemento a filtrar.
 * @param <V> El tipo del valor a comparar.
 */
public class EqualFiltrator<T, V> implements Filtrator<T> {

    private final Function<T, V> extractor;
    private final V value;

    /**
     * Crea un EqualFiltrator.
     *
     * @param extractor Función para extraer el valor del elemento.
     * @param value     Valor con el que comparar.
     * @throws NullPointerException si el extractor es null.
     */
    public EqualFiltrator(Function<T, V> extractor, V value) {
        this.extractor = Objects.requireNonNull(extractor, "El extractor no puede ser null.");
        this.value = value;
    }

    @Override
    public boolean cumple(T elemento) {
        if (elemento == null) {
            return false;
        }
        return Objects.equals(extractor.apply(elemento), value);
    }
}
