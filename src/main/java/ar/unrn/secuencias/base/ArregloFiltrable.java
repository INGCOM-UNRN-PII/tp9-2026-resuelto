package ar.unrn.secuencias.base;

import ar.unrn.secuencias.filtrator.Filtrator;
import ar.unrn.secuencias.interfaces.Filtrable;
import ar.unrn.secuencias.interfaces.Indexable;

import java.util.Iterator;

public class ArregloFiltrable <T> extends ArregloDinamico<T> implements Filtrable<T> {

//TODO: Implementar
    @Override
    public Iterator<T> filtrar(Filtrator<T> criterio) {
        return new Iterator<T>() {
            @Override
            public boolean hasNext() {
                return false;
            }

            @Override
            public T next() {
                return null;
            }
        };
    }
}
