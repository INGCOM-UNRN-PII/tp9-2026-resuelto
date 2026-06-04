package ar.unrn.secuencias.interfaces;

import ar.unrn.secuencias.excepciones.CapacidadExcedidaException;
import ar.unrn.secuencias.excepciones.ElementoNuloException;
import ar.unrn.secuencias.excepciones.IndiceFueraDeRangoException;

/**
 * Define un contrato para secuencias que pueden alterar su tamaño lógico dinámicamente.
 * Extiende {@link Indexable}, heredando sus garantías de acceso posicional.
 *
 * <h3>Contratos de Mutación Estructural</h3>
 * <ul>
 *   <li><b>Desplazamiento (Shift):</b> Al remover un elemento en {@code i}, todos los
 *       elementos en {@code j > i} deben desplazarse a {@code j-1}.</li>
 *   <li><b>Consistencia de Largo:</b> Cualquier operación de agregado o remoción exitosa
 *       debe reflejarse inmediatamente en el valor retornado por {@link #largo()}.</li>
 *   <li><b>Fail-Fast:</b> Ante violaciones de capacidad o nulidad, la estructura debe
 *       lanzar la excepción antes de realizar cualquier cambio parcial en el estado interno.</li>
 * </ul>
 *
 * @param <T> El tipo de los elementos contenidos.
 */
public interface Expandable<T> extends Indexable<T> {

    /**
     * Inserta el elemento al final de la secuencia.
     *
     * @param valor Elemento a anexar.
     *
     * @throws ElementoNuloException      si {@code valor == null}
     *                                    y la implementación es no-nula.
     * @throws CapacidadExcedidaException si se alcanza
     *                                    un límite físico infranqueable.
     * @contract.post {@code largo() == old.largo() + 1} y {@code obtener(largo()-1) == valor}.
     */
    void agregar(T valor);

    /**
     * Elimina el elemento en la posición indicada y compacta la secuencia.
     *
     * @param indice Posición del elemento a eliminar.
     *
     * @return El elemento que fue removido.
     * @throws IndiceFueraDeRangoException si
     *                                     {@code indice < 0 || indice >= largo()}.
     * @contract.pre {@code indice >= 0 && indice < largo()}
     * @contract.post {@code largo() == old.largo() - 1} y los elementos posteriores
     * se desplazan una posición a la izquierda.
     */
    T remover(int indice);
}