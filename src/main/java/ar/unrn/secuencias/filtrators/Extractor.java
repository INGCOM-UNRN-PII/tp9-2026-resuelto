package ar.unrn.secuencias.filtrators;

import ar.unrn.secuencias.interfaces.Filtrator;

/**
 * Define un contrato para extraer un valor de un objeto de tipo {@code T}.
 *
 * <p>Esta interfaz actúa como un desacoplador entre la lógica de comparación
 * y el acceso a los datos de los objetos. Reemplaza las interfaces funcionales
 * estándar para alinearse con un diseño puramente orientado a objetos.</p>
 *
 * @param <T> El tipo del objeto origen del cual se extraerá la información.
 * @param <V> El tipo del valor que será extraído.
 */
public interface Extractor<T, V> {
    /**
     * Extrae un valor específico del objeto proporcionado.
     *
     * @param objeto El objeto del cual extraer la información. No debe ser nulo.
     * @return El valor extraído de tipo {@code V}. Puede ser nulo dependiendo del campo.
     */
    V extraer(T objeto);
}
