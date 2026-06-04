package ar.unrn.secuencias.comparators;

import ar.unrn.secuencias.base.ArregloDinamico;
import ar.unrn.secuencias.interfaces.Indexable;

import java.util.Comparator;

/**
 * Implementación de un comparador que encadena múltiples criterios de comparación.
 *
 * <p>Esta clase permite combinar varios {@link Comparator} en un orden de prioridad
 * definido. Al comparar dos objetos, evalúa los comparadores secuencialmente hasta
 * encontrar uno que retorne un valor distinto de cero. Si todos los comparadores
 * consideran que los objetos son iguales, el resultado final es cero.</p>
 *
 * @param <T> El tipo de objetos que este comparador puede comparar.
 */
public class ComparatorCompuesto<T> implements Comparator<T> {

    /**
     * Colección ordenada de comparadores que definen los criterios de ordenamiento.
     */
    private final Indexable<Comparator<T>> comparators;

    /**
     * Crea un comparador compuesto a partir de una lista variable de comparadores.
     *
     * <p>El orden de los argumentos define la prioridad de los criterios de
     * comparación.</p>
     *
     * @param comparators los comparadores a encadenar, en orden de importancia.
     */
    @SafeVarargs
    public ComparatorCompuesto(Comparator<T>... comparators) {
        this.comparators = new ArregloDinamico<Comparator<T>>(comparators);
    }

    /**
     * Compara dos objetos utilizando la cadena de comparadores.
     *
     * @param o1 el primer objeto a comparar.
     * @param o2 el segundo objeto a comparar.
     *
     * @return el resultado del primer comparador que encuentre una diferencia, o cero si
     * son iguales para todos.
     */
    @Override
    public int compare(T o1, T o2) {
        for (Comparator<T> comparator : comparators) {
            int result = comparator.compare(o1, o2);
            if (result != 0) {
                return result;
            }
        }
        return 0;
    }
}