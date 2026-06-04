package ar.unrn.secuencias.interfaces;

import java.util.Iterator;

/**
 * Define un contrato para secuencias que pueden ser filtradas basándose en un criterio.
 *
 * <p>Las implementaciones de esta interfaz permiten obtener una vista filtrada de los
 * elementos que cumplen con un predicado específico, sin alterar la secuencia
 * original.</p>
 *
 * @param <T> El tipo de elementos contenidos en la secuencia.
 */
public interface Filtrable<T> {

    /**
     * Retorna un iterador que permite recorrer únicamente los elementos que cumplen con
     * el criterio de filtrado provisto.
     *
     * <p>La evaluación del criterio se realiza de forma perezosa (lazy) o bajo demanda
     * durante la iteración. El iterador retornado no debe permitir la modificación de la
     * secuencia original.</p>
     *
     * @param criterio El predicado que define qué elementos incluir en el resultado.
     *
     * @return Un {@link Iterator} que contiene solo los elementos que satisfacen
     * {@code criterio.cumple(e)}.
     *
     * @contract.pre {@code criterio != null}
     * @contract.post El iterador retornado solo contiene elementos donde
     * {@code criterio.cumple(elemento)} es {@code true}.
     */
    Iterable<T> filtrar(Filtrator<T> criterio);
}

