package ar.unrn.secuencias.interfaces;

import ar.unrn.secuencias.excepciones.ElementoInvalidoException;
import ar.unrn.secuencias.excepciones.ElementoNuloException;
import ar.unrn.secuencias.excepciones.IndiceFueraDeRangoException;

/**
 * Define un contrato estricto para estructuras de datos que representan una secuencia
 * ordenada y genérica de elementos accesibles mediante un índice numérico.
 *
 * <h3>Contratos y Garantías</h3>
 * <ul>
 *   <li><b>Índice Base Cero:</b> El primer elemento reside en el índice 0 y el último
 *       en {@code largo() - 1}. Cualquier desviación de esta convención es inválida.</li>
 *   <li><b>Invariante de Largo:</b> El valor retornado por {@link #largo()} debe ser
 *       siempre no negativo y debe representar la cantidad exacta de elementos
 *       consultables.</li>
 *   <li><b>Acceso Atómico:</b> Las operaciones de lectura y modificación deben ser
 *       atómicas respecto al estado interno; no se permiten estados inconsistentes
 *       durante la ejecución de estos métodos.</li>
 * </ul>
 *
 * @param <T> El tipo de los elementos contenidos. Debe ser consistente en toda la secuencia.
 */
public interface Indexable<T> extends Iterable<T> {

    /**
     * Reemplaza el elemento en la posición especificada por el valor provisto.
     *
     * @param indice Ubicación base cero a modificar.
     * @param valor  Nuevo elemento a almacenar.
     *
     * @throws IndiceFueraDeRangoException si
     *                                     {@code indice < 0 || indice >= largo()}.
     * @throws ElementoInvalidoException   si
     *                                     el valor viola las reglas de integridad (ej. tipos incompatibles).
     * @throws ElementoNuloException       si la
     *                                     implementación prohíbe explícitamente valores {@code null}.
     * @contract.pre {@code indice >= 0 && indice < largo()}
     * @contract.post {@code obtener(indice) == valor} y el {@code largo()} permanece inalterado.
     */
    void modificar(int indice, T valor);

    /**
     * Recupera el elemento almacenado en la posición indicada.
     *
     * @param indice Ubicación base cero del elemento.
     *
     * @return El elemento en la posición {@code indice}. Puede ser {@code null}
     * solo si la implementación lo permite y fue almacenado previamente.
     * @throws IndiceFueraDeRangoException si
     *                                     {@code indice < 0 || indice >= largo()}.
     * @contract.pre {@code indice >= 0 && indice < largo()}
     * @contract.post El estado de la secuencia no se modifica.
     */
    T obtener(int indice);

    /**
     * Retorna el tamaño lógico actual de la secuencia.
     *
     * @return Cantidad de elementos (>= 0).
     * @contract.post El valor retornado define el límite superior exclusivo
     * para las operaciones de acceso.
     */
    int largo();
}
