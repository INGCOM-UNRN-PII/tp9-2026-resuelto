package ar.unrn.secuencias.interfaces;

import ar.unrn.secuencias.excepciones.ElementoNuloException;

/**
 * Extiende {@link Indexable} para proveer capacidades de localización de elementos.
 *
 * <h3>Contratos de Búsqueda</h3>
 * <ul>
 *   <li><b>Identidad:</b> La búsqueda DEBE basarse en {@link Object#equals(Object)}.
 *       Si el elemento buscado es {@code null}, se busca la primera/última
 *       posición donde {@code obtener(i) == null}.</li>
 *   <li><b>Consistencia:</b> Si {@code contiene(e)} es true, {@code indiceDe(e)}
 *       debe retornar un valor {@code >= 0}.</li>
 *   <li><b>Ausencia:</b> Si el elemento no existe, los métodos de índice deben
 *       retornar {@code -1} invariablemente.</li>
 * </ul>
 *
 * @param <T> Tipo de los elementos.
 */
public interface Buscable<T> extends Indexable<T> {

    /**
     * Verifica la existencia de un elemento.
     *
     * @param elemento Objeto a buscar (puede ser {@code null}).
     *
     * @return {@code true} si existe al menos una coincidencia.
     * @throws ElementoNuloException si la
     *                               implementación no permite buscar nulos.
     */
    boolean contiene(T elemento);

    boolean contiene(Filtrator<T> criterio);

    /**
     * Localiza la primera ocurrencia del elemento.
     *
     * @param elemento Objeto a buscar.
     *
     * @return Índice base cero o -1 si no se encuentra.
     * @contract.post {@code result == -1 || obtener(result).equals(elemento)}
     */
    int indiceDe(T elemento);
    int indiceDe(Filtrator<T> criterio);


    /**
     * Localiza la última ocurrencia del elemento.
     *
     * @param elemento Objeto a buscar.
     *
     * @return Índice base cero o -1 si no se encuentra.
     * @contract.post {@code result == -1 || obtener(result).equals(elemento)}
     */
    int ultimoIndiceDe(T elemento);
    int ultimoIndiceDe(Filtrator<T> criterio);

    int coincidencias(Filtrator<T> criterio);
}
