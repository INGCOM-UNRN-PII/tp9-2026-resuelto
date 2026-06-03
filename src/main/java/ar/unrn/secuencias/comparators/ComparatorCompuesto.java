package ar.unrn.secuencias.comparators;

import ar.unrn.secuencias.base.ArregloDinamico;
import ar.unrn.secuencias.interfaces.Indexable;
import java.util.Comparator;

public class ComparatorCompuesto<T> implements Comparator<T> {

    private final Indexable<Comparator<T>> comparators;

    @SafeVarargs
    public ComparatorCompuesto(Comparator<T>... comparators) {
        this.comparators = new ArregloDinamico<Comparator<T>>(comparators);
    }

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