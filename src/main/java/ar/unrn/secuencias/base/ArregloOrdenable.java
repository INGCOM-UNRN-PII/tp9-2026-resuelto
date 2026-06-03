package ar.unrn.secuencias.base;

import ar.unrn.secuencias.interfaces.Indexable;
import ar.unrn.secuencias.interfaces.Ordenable;

import java.util.Comparator;
import java.util.Iterator;

/**
 * Implementación de una secuencia dinámica que proporciona iteración ordenada.
 *
 * <p>Esta clase extiende ArregloDinamico e implementa la interfaz Ordenable,
 * permitiendo obtener un iterador que retorna los elementos ordenados según
 * un comparador especificado. Utiliza búsqueda perezosa (lazy search) sin
 * crear copias, haciendo que el espacio sea O(n) pero el tiempo sea O(n²)
 * en la iteración.</p>
 *
 * @param <T> tipo de elemento almacenado.
 */
public class ArregloOrdenable<T> extends ArregloDinamico<T> implements Ordenable<T> {

    public ArregloOrdenable() {
        super();
    }

    public ArregloOrdenable(int capacidad) {
        super(capacidad);
    }

    public ArregloOrdenable(Indexable<T> wrap) {
        super(wrap);
    }

    @Override
    public Iterable<T> ordenadoPor(Comparator<T> comparador) {
        return new Iterable<T>() {
            @Override
            public Iterator<T> iterator() {
                return new Iterator<T>() {
                    /**
                     * Indica qué elementos ya han sido visitados por el iterador.
                     */
                    private final boolean[] visitados = new boolean[ArregloOrdenable.this.largo()];

                    /**
                     * Cantidad de elementos visitados hasta ahora.
                     */
                    private int elementosVisitados = 0;

                    /**
                     * Verifica si existen más elementos por recorrer en orden.
                     *
                     * @return true si hay al menos un elemento más no visitado.
                     */
                    @Override
                    public boolean hasNext() {
                        return elementosVisitados < ArregloOrdenable.this.largo();
                    }

                    /**
                     * Obtiene el siguiente elemento en orden.
                     *
                     * <p>Busca linealmente el elemento más pequeño (según el comparador)
                     * entre los elementos no visitados, lo marca como visitado y lo retorna.</p>
                     *
                     * @return el próximo elemento según el orden especificado.
                     * @throws java.util.NoSuchElementException si no hay más elementos.
                     */
                    @Override
                    public T next() {
                        if (!hasNext()) {
                            throw new java.util.NoSuchElementException("No hay más elementos");
                        }

                        int indiceMenor = obtenerIndiceElementoMenor(comparador);
                        visitados[indiceMenor] = true;
                        elementosVisitados++;

                        return ArregloOrdenable.this.obtener(indiceMenor);
                    }

                    /**
                     * Localiza el índice del elemento no visitado más pequeño según el comparador.
                     *
                     * <p>Recorre linealmente todos los elementos sin visitar y retorna el índice
                     * del que es menor según el criterio de comparación.</p>
                     *
                     * @param comparador el criterio de comparación.
                     * @return el índice del elemento más pequeño no visitado.
                     */
                    private int obtenerIndiceElementoMenor(Comparator<T> comparador) {
                        int indiceMenor = -1;

                        for (int i = 0; i < ArregloOrdenable.this.largo(); i++) {
                            if (!visitados[i]) {
                                if (indiceMenor == -1 ||
                                        comparador.compare(ArregloOrdenable.this.obtener(i),
                                                ArregloOrdenable.this.obtener(indiceMenor)) < 0) {
                                    indiceMenor = i;
                                }
                            }
                        }

                        return indiceMenor;
                    }
                };
            }
        };
    }

}
