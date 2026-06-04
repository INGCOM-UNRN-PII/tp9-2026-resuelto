package ar.unrn.secuencias.base.decorator;

import ar.unrn.secuencias.base.decorator.abstracto.IndexableDecorable;
import ar.unrn.secuencias.interfaces.Filtrable;
import ar.unrn.secuencias.interfaces.Filtrator;
import ar.unrn.secuencias.interfaces.Indexable;

import javax.annotation.Nullable;
import java.util.Iterator;

/**
 * Decorador que añade capacidades de filtrado a una secuencia {@link Indexable}.
 *
 * <p>Esta clase implementa el patrón Decorator, permitiendo obtener vistas
 * filtradas de los elementos de cualquier estructura indexable sin modificarla. El
 * filtrado se realiza de manera perezosa a través de un iterador personalizado.</p>
 *
 * @param <T> El tipo de elementos contenidos.
 */
public class FiltrableDecorador<T> extends IndexableDecorable<T>
                                   implements Filtrable<T> {

    /**
     * Crea un nuevo decorador de filtrado para la secuencia especificada.
     *
     * @param decorado la secuencia a la cual añadir capacidades de filtrado.
     *
     * @throws NullPointerException si decorado es null.
     */
    public FiltrableDecorador(Indexable<T> decorado) {
        super(decorado);
    }

    /**
     * Retorna un iterador que itera únicamente sobre los elementos que cumplen el
     * criterio.
     *
     * <p>El iterador evaluará cada elemento contra el filtrator proporcionado
     * y solo retornará aquellos para los cuales el método {@code cumple()} retorna true.
     * El orden de iteración se preserva respecto al orden original de la secuencia.</p>
     *
     * @param criterio el predicado que define qué elementos incluir.
     *
     * @return un iterador que retorna solo los elementos que cumplen el criterio.
     *
     * @contract.pre criterio != null
     * @contract.post el iterador comienza en el primer elemento que cumple el criterio,
     * o hasNext() retorna false si ninguno cumple.
     */
    @Override
    public Iterable<T> filtrar(Filtrator<T> criterio) {
        return new Iterable<T>() {
            /**
             * Crea un iterador que expone solo elementos que cumplen el criterio.
             *
             * @return iterador de coincidencias.
             */
            @Override
            public Iterator<T> iterator() {
                return new Iterator<T>() {
                    /**
                     * Posicion de exploracion actual sobre la secuencia base.
                     */
                    private int indice = 0;

                    /**
                     * Proximo indice que cumple el criterio o null si no existe.
                     */
                    @Nullable
                    private Integer proximoIndiceValido =
                            obtenerProximoIndiceValido(indice);

                    /**
                     * Indica si queda alguna coincidencia por iterar.
                     *
                     * @return true cuando existe un siguiente elemento filtrado.
                     */
                    @Override
                    public boolean hasNext() {
                        return proximoIndiceValido != null;
                    }

                    /**
                     * Retorna la siguiente coincidencia y avanza el cursor interno.
                     *
                     * @return siguiente elemento que cumple el criterio.
                     * @throws java.util.NoSuchElementException si no quedan
                     * coincidencias.
                     */
                    @Override
                    public T next() {
                        if (proximoIndiceValido == null) {
                            throw new java.util.NoSuchElementException("No hay más " +
                                    "elementos que coincidan");
                        }
                        T elemento = obtener(proximoIndiceValido);
                        indice = proximoIndiceValido + 1;
                        proximoIndiceValido = obtenerProximoIndiceValido(indice);
                        return elemento;
                    }

                    /**
                     * Busca el siguiente indice que satisfaga el criterio desde una
                     * posicion dada.
                     *
                     * @param desde posicion inicial de busqueda.
                     *
                     * @return indice valido o null si no hay mas coincidencias.
                     */
                    @Nullable
                    private Integer obtenerProximoIndiceValido(int desde) {
                        for (int i = desde; i < largo(); i++) {
                            if (criterio.cumple(obtener(i))) {
                                return i;
                            }
                        }
                        return null;
                    }
                };
            }
        };
    }
}
