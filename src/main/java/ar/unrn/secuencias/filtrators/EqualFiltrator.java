package ar.unrn.secuencias.filtrators;

import ar.unrn.secuencias.interfaces.Filtrator;

/**
 * Implementación de {@link Filtrator} que evalúa la igualdad entre un valor
 * extraído de un elemento y un valor de referencia.
 *
 * <p>Esta clase utiliza un {@link Extractor} para obtener el dato relevante
 * del objeto a evaluar, permitiendo que la lógica de comparación sea
 * genérica y reutilizable.</p>
 *
 * @param <T> El tipo del elemento a evaluar.
 * @param <V> El tipo del valor que se comparará.
 */
public class EqualFiltrator<T, V> implements Filtrator<T> {

    /** Objeto encargado de obtener el valor a comparar desde el elemento. */
    private final Extractor<T, V> extractor;
    /** Valor de referencia para la comparación de igualdad. */
    private final V value;

    /**
     * Construye un nuevo filtrador de igualdad.
     *
     * @param extractor Objeto para extraer el valor del elemento. No debe ser nulo.
     * @param value     Valor con el que comparar. Puede ser nulo.
     * @throws NullPointerException si el extractor es nulo.
     */
    public EqualFiltrator(Extractor<T, V> extractor, V value) {
        if (extractor == null) {
            throw new NullPointerException("El extractor no puede ser null.");
        }
        this.extractor = extractor;
        this.value = value;
    }

    /**
     * Evalúa si el elemento cumple con el criterio de igualdad.
     *
     * @param elemento El objeto a evaluar.
     * @return {@code true} si el valor extraído es igual al valor de referencia;
     *         {@code false} si el elemento es nulo o no coincide.
     */
    @Override
    public boolean cumple(T elemento) {
        if (elemento == null) {
            return false;
        }
        V valorExtraido = extractor.extraer(elemento);
        if (valorExtraido == null) {
            return value == null;
        }
        return valorExtraido.equals(value);
    }
}
