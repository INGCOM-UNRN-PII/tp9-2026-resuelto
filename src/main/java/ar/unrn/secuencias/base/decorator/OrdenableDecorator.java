package ar.unrn.secuencias.base.decorator;

import ar.unrn.secuencias.interfaces.Indexable;
import ar.unrn.secuencias.interfaces.Ordenable;

import java.util.Comparator;
import java.util.Iterator;

/**
 * Decorador que añade capacidades de iteración ordenada a una secuencia
 * {@link Indexable}.
 *
 * <p>Esta clase implementa el patrón Decorator, permitiendo obtener un iterador
 * que retorna los elementos ordenados según un comparador sin modificar la secuencia
 * original. Utiliza búsqueda perezosa (lazy search) para minimizar el uso de memoria
 * adicional.</p>
 *
 * @param <T> tipo de elemento almacenado.
 */
public class OrdenableDecorator<T> extends SecuenciaDecorator<T> implements Ordenable<T> {

    /**
     * Crea un nuevo decorador de ordenamiento para la secuencia especificada.
     *
     * @param decorado la secuencia a la cual añadir capacidades de ordenamiento.
     *
     * @throws NullPointerException si decorado es null.
     */
    public OrdenableDecorator(Indexable<T> decorado) {
        super(decorado);
    }

    /**
     * Provee una vista iterable cuyos elementos se recorren en orden ascendente segun el
     * comparador indicado, sin modificar la secuencia original.
     *
     * @param comparador criterio de orden relativo entre elementos.
     *
     * @return iterable ordenado por el comparador.
     */
    @Override
    public Iterable<T> ordenadoPor(Comparator<T> comparador) {
        return new Iterable<T>() {
            /**
             * Crea un iterador ordenado con seleccion incremental de minimos.
             *
             * @return iterador que recorre elementos en orden.
             */
            @Override
            public Iterator<T> iterator() {
                return new Iterator<T>() {
                    /**
                     * Marca que indices de la secuencia ya fueron emitidos.
                     */
                    private final boolean[] visitados =
                            new boolean[OrdenableDecorator.this.largo()];

                    /**
                     * Cantidad de elementos ya retornados por el iterador.
                     */
                    private int elementosVisitados = 0;

                    /**
                     * Informa si quedan elementos por devolver.
                     *
                     * @return true si hay elementos pendientes.
                     */
                    @Override
                    public boolean hasNext() {
                        return elementosVisitados < OrdenableDecorator.this.largo();
                    }

                    /**
                     * Retorna el proximo elemento en orden y marca su indice como
                     * visitado.
                     *
                     * @return siguiente elemento segun el orden definido por el
                     * comparador.
                     * @throws java.util.NoSuchElementException si no quedan elementos.
                     */
                    @Override
                    public T next() {
                        if (!hasNext()) {
                            throw new java.util.NoSuchElementException("No hay más " +
                                    "elementos");
                        }

                        int indiceMenor = obtenerIndiceElementoMenor(comparador);
                        visitados[indiceMenor] = true;
                        elementosVisitados++;

                        return OrdenableDecorator.this.obtener(indiceMenor);
                    }

                    /**
                     * Busca entre los no visitados el indice cuyo elemento es menor.
                     *
                     * @param comparador comparador para determinar el menor.
                     *
                     * @return indice del elemento menor aun no visitado.
                     */
                    private int obtenerIndiceElementoMenor(Comparator<T> comparador) {
                        int indiceMenor = -1;

                        for (int i = 0; i < OrdenableDecorator.this.largo(); i++) {
                            if (!visitados[i]) {
                                if (indiceMenor == -1 ||
                                        comparador.compare(OrdenableDecorator.this.obtener(i),
                                                OrdenableDecorator.this.obtener(indiceMenor)) < 0) {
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
