package ar.unrn.secuencias.base.decorator;

import ar.unrn.secuencias.interfaces.Indexable;
import ar.unrn.secuencias.interfaces.Ordenable;

import java.util.Comparator;
import java.util.Iterator;

import java.util.Objects;

/**
 * Decorador que añade capacidades de iteración ordenada a una secuencia {@link Indexable}.
 *
 * <p>Esta clase implementa el patrón Decorator, permitiendo obtener un iterador
 * que retorna los elementos ordenados según un comparador sin modificar la secuencia original.
 * Utiliza búsqueda perezosa (lazy search) para minimizar el uso de memoria adicional.</p>
 *
 * @param <T> tipo de elemento almacenado.
 */
public class OrdenableDecorator<T> extends FiltrableDecorador<T> implements Ordenable<T>{

    /**
     * Crea un nuevo decorador de ordenamiento para la secuencia especificada.
     *
     * @param decorado la secuencia a la cual añadir capacidades de ordenamiento.
     * @throws NullPointerException si decorado es null.
     */
    public OrdenableDecorator(Indexable<T> decorado) {
        super(decorado);
    }

    @Override
    public Iterable<T> ordenadoPor(Comparator<T> comparador) {
        return new Iterable<T>() {
            @Override
            public Iterator<T> iterator() {
                return new Iterator<T>() {
                    private final boolean[] visitados = new boolean[OrdenableDecorator.this.largo()];
                    private int elementosVisitados = 0;

                    @Override
                    public boolean hasNext() {
                        return elementosVisitados < OrdenableDecorator.this.largo();
                    }

                    @Override
                    public T next() {
                        if (!hasNext()) {
                            throw new java.util.NoSuchElementException("No hay más elementos");
                        }

                        int indiceMenor = obtenerIndiceElementoMenor(comparador);
                        visitados[indiceMenor] = true;
                        elementosVisitados++;

                        return OrdenableDecorator.this.obtener(indiceMenor);
                    }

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
