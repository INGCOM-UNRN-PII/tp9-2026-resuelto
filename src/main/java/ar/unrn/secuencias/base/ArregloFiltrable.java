package ar.unrn.secuencias.base;

import ar.unrn.secuencias.interfaces.Filtrable;
import ar.unrn.secuencias.interfaces.Filtrator;

import javax.annotation.Nullable;
import java.util.Iterator;

/**
 * Implementación de una secuencia dinámica que soporta operaciones de filtrado.
 *
 * <p>Esta clase extiende {@link ArregloDinamico} e implementa {@link Filtrable},
 * permitiendo obtener vistas filtradas de los elementos almacenados. El filtrado
 * se realiza de manera perezosa a través de un iterador personalizado.</p>
 *
 * @param <T> El tipo de elementos contenidos.
 */
public class ArregloFiltrable<T> extends ArregloDinamico<T> implements Filtrable<T> {

    /**
     * Retorna un iterador que itera únicamente sobre los elementos que cumplen el criterio.
     *
     * <p>El iterador evaluará cada elemento contra el filtrator proporcionado
     * y solo retornará aquellos para los cuales el método {@code cumple()} retorna true.
     * El orden de iteración se preserva respecto al orden original de la secuencia.</p>
     *
     * @param criterio el predicado que define qué elementos incluir.
     *
     * @return un iterador que retorna solo los elementos que cumplen el criterio.
     * @contract.pre criterio != null
     * @contract.post el iterador comienza en el primer elemento que cumple el criterio,
     * o hasNext() retorna false si ninguno cumple.
     */
    @Override
    public Iterator<T> filtrar(Filtrator<T> criterio) {
        return new Iterator<T>() {
            private int indice = 0;
            /*
             * Verificar que al menos exista uno que cumpla con este criterio es fundamental para respetar el contrato de Iterable.
             */
            @Nullable
            private Integer proximoIndiceValido = obtenerProximoIndiceValido(indice);

            /**
             * Verifica si existen más elementos que cumplan el criterio.
             *
             * @return true si hay al menos un elemento más que satisface el filtro.
             */
            @Override
            public boolean hasNext() {
                return proximoIndiceValido != null;
            }

            /**
             * Obtiene el siguiente elemento que cumple el criterio.
             *
             * @return el próximo elemento que satisface el predicado.
             * @throws java.util.NoSuchElementException si no hay más elementos que cumplan.
             */
            @Override
            public T next() {
                if (proximoIndiceValido == null) {
                    throw new java.util.NoSuchElementException("No hay más elementos que coincidan");
                }
                T elemento = obtener(proximoIndiceValido);
                indice = proximoIndiceValido + 1;
                proximoIndiceValido = obtenerProximoIndiceValido(indice);
                return elemento;
            }

            /**
             * Localiza el próximo índice cuyo elemento satisface el criterio.
             *
             * <p>Método interno que itera linealmente desde la posición indicada
             * hasta encontrar un elemento que cumpla con el filtrator o alcanzar
             * el final de la secuencia.</p>
             *
             * @param desde la posición desde donde comenzar la búsqueda (inclusive).
             * @return el índice del próximo elemento que cumple, o null si no existe.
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
}
