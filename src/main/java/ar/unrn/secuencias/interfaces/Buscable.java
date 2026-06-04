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
     * Verifica la existencia de un elemento basado en igualdad de objetos.
     *
     * @param elemento Objeto a buscar (puede ser {@code null}).
     *
     * @return {@code true} si existe al menos una coincidencia según
     * {@link Object#equals(Object)}.
     *
     * @throws ElementoNuloException si la implementación no permite buscar nulos.
     */
    boolean contiene(T elemento);

    /**
     * Verifica la existencia de al menos un elemento que cumpla con el criterio.
     *
     * @param criterio El predicado a evaluar.
     *
     * @return {@code true} si al menos un elemento satisface {@code criterio.cumple(e)}.
     *
     * @contract.pre {@code criterio != null}
     */
    boolean contiene(Filtrator<T> criterio);

    /**
     * Localiza la primera ocurrencia del elemento.
     *
     * @param elemento Objeto a buscar.
     *
     * @return Índice base cero o -1 si no se encuentra.
     *
     * @contract.post {@code result == -1 || obtener(result).equals(elemento)}
     */
    int indiceDe(T elemento);

    /**
     * Localiza la primera ocurrencia de un elemento que cumpla con el criterio.
     *
     * @param criterio El predicado a evaluar.
     *
     * @return Índice base cero de la primera coincidencia o -1 si no se encuentra.
     *
     * @contract.pre {@code criterio != null}
     * @contract.post {@code result == -1 || criterio.cumple(obtener(result))}
     */
    int indiceDe(Filtrator<T> criterio);

    /**
     * Localiza la última ocurrencia del elemento.
     *
     * @param elemento Objeto a buscar.
     *
     * @return Índice base cero o -1 si no se encuentra.
     *
     * @contract.post {@code result == -1 || obtener(result).equals(elemento)}
     */
    int ultimoIndiceDe(T elemento);

    /**
     * Localiza la última ocurrencia de un elemento que cumpla con el criterio.
     *
     * @param criterio El predicado a evaluar.
     *
     * @return Índice base cero de la última coincidencia o -1 si no se encuentra.
     *
     * @contract.pre {@code criterio != null}
     * @contract.post {@code result == -1 || criterio.cumple(obtener(result))}
     */
    int ultimoIndiceDe(Filtrator<T> criterio);

    /**
     * Cuenta la cantidad de elementos que cumplen con el criterio especificado.
     *
     * @param criterio El predicado a evaluar.
     *
     * @return Cantidad de elementos que satisfacen la condición (>= 0).
     *
     * @contract.pre {@code criterio != null}
     * @contract.post {@code result >= 0 && result <= largo()}
     */
    int cuantosCoinciden(Filtrator<T> criterio);


    Iterable<T> coincidencias(Filtrator<T> criterio);
}
