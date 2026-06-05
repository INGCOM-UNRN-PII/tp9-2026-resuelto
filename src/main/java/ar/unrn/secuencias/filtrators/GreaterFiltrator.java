package ar.unrn.secuencias.filtrators;

import ar.unrn.secuencias.interfaces.Filtrator;

/**
 * Un Filtrator que evalúa si un valor extraído de un elemento es mayor que un valor dado.
 *
 * @param <T> El tipo del elemento a filtrar.
 * @param <V> El tipo del valor comparable a extraer.
 */
public class GreaterFiltrator<T, V extends Comparable<V>> implements Filtrator<T> {

    private final Extractor<T, V> extractor;
    private final V value;

    /**
     * Crea un GreaterFiltrator.
     *
     * @param extractor Objeto para extraer el valor del elemento.
     * @param value     Valor con el que comparar.
     * @throws NullPointerException si el extractor o el valor son null.
     */
    public GreaterFiltrator(Extractor<T, V> extractor, V value) {
        if (extractor == null || value == null) {
            throw new NullPointerException("Ni el extractor ni el valor pueden ser null.");
        }
        this.extractor = extractor;
        this.value = value;
    }

    @Override
    public boolean cumple(T elemento) {
        if (elemento == null) {
            return false;
        }
        V extracted = extractor.extraer(elemento);
        return extracted != null && extracted.compareTo(value) > 0;
    }
}
