package ar.unrn.secuencias.base;

import ar.unrn.secuencias.interfaces.Ordenable;

import java.util.Comparator;
import java.util.Iterator;

/**
 * Implementación de una secuencia dinámica que proporciona iteración ordenada.
 *
 * <p>Esta clase extiende ArregloDinamico e implementa la interfaz Ordenable,
 * permitiendo obtener un iterador que retorna los elementos ordenados según
 * un comparador especificado, sin modificar la estructura original.</p>
 *
 * @param <T> tipo de elemento almacenado.
 */
public class ArregloOrdenable<T> extends ArregloDinamico<T> implements Ordenable<T> {

    /**
     * Retorna un iterador que itera sobre los elementos en orden según el comparador.
     *
     * <p>El método crea una copia de los elementos, la ordena usando algoritmo
     * de inserción, y retorna un iterador sobre la copia ordenada. La secuencia
     * original permanece inalterada.</p>
     *
     * @param comparador el criterio de ordenamiento a aplicar.
     * @return un iterador que retorna los elementos ordenados según el comparador.
     * @contract.pre comparador != null
     * @contract.post el iterador comienza en el primer elemento del orden especificado,
     *                 y la secuencia original permanece sin modificaciones.
     */
    @Override
    public Iterator<T> ordenar(Comparator<T> comparador) {
        return new Iterator<T>() {
            /**
             * Copia de elementos ordenada según el comparador.
             */
            private final ArregloDinamico<T> ordenados = crearCopiaOrdenada(comparador);

            /**
             * Índice actual de iteración.
             */
            private int indice = 0;

            /**
             * Verifica si existen más elementos por recorrer en orden.
             *
             * @return true si hay al menos un elemento más en la secuencia ordenada.
             */
            @Override
            public boolean hasNext() {
                return indice < ordenados.largo();
            }

            /**
             * Obtiene el siguiente elemento en orden.
             *
             * @return el próximo elemento según el orden especificado.
             * @throws java.util.NoSuchElementException si no hay más elementos.
             */
            @Override
            public T next() {
                if (!hasNext()) {
                    throw new java.util.NoSuchElementException("No hay más elementos");
                }
                return ordenados.obtener(indice++);
            }
        };
    }

    /**
     * Crea una copia de la secuencia y la ordena según el comparador.
     *
     * <p>Método privado que realiza la copia profunda de elementos y aplica
     * ordenamiento por inserción. Garantiza que la secuencia original no sea
     * modificada.</p>
     *
     * @param comparador el criterio de comparación para ordenar.
     * @return un nuevo ArregloDinamico con los elementos ordenados.
     */
    private ArregloDinamico<T> crearCopiaOrdenada(Comparator<T> comparador) {
        ArregloDinamico<T> copia = new ArregloDinamico<>();

        for (int i = 0; i < this.largo(); i++) {
            copia.agregar(this.obtener(i));
        }

        ordenarPorInsercion(copia, comparador);
        return copia;
    }

    /**
     * Ordena in-place una secuencia usando el algoritmo de inserción.
     *
     * <p>Algoritmo estable que recorre la secuencia e inserta cada elemento
     * en la posición correcta respecto a los elementos ya ordenados. Complejidad
     * O(n²) en peor caso, pero eficiente para secuencias pequeñas.</p>
     *
     * @param arreglo la secuencia a ordenar.
     * @param comparador el criterio de comparación.
     */
    private void ordenarPorInsercion(ArregloDinamico<T> arreglo, Comparator<T> comparador) {
        for (int i = 1; i < arreglo.largo(); i++) {
            T clave = arreglo.obtener(i);
            int j = i - 1;

            while (j >= 0 && comparador.compare(arreglo.obtener(j), clave) > 0) {
                arreglo.modificar(j + 1, arreglo.obtener(j));
                j--;
            }

            arreglo.modificar(j + 1, clave);
        }
    }
}
