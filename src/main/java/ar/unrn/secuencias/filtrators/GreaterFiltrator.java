package ar.unrn.secuencias.filtrators;

import ar.unrn.secuencias.interfaces.Filtrator;
import java.util.Objects;
import java.util.function.Function;

/**
 * Un Filtrator que evalúa si un valor extraído de un elemento es mayor que un valor dado.
 *
 * @param <T> El tipo del elemento a filtrar.
 * @param <V> El tipo del valor comparable a extraer.
 */
public class GreaterFiltrator<T, V extends Comparable<V>> implements Filtrator<T> {

    private final Function<T, V> extractor;
    private final V value;

    /**
     * Crea un GreaterFiltrator.
     *
     * @param extractor Función para extraer el valor del elemento.
     * @param value     Valor con el que comparar.
     * @throws NullPointerException si el extractor o el valor son null.
     */
    public GreaterFiltrator(Function<T, V> extractor, V value) {
        this.extractor = Objects.requireNonNull(extractor, "El extractor no puede ser null.");
        this.value = Objects.requireNonNull(value, "El valor de comparación no puede ser null.");
    }

    @Override
    public boolean cumple(T elemento) {
        if (elemento == null) {
            return false;
        }
        V extracted = extractor.apply(elemento);
        return extracted != null && extracted.compareTo(value) > 0;
    }
}
