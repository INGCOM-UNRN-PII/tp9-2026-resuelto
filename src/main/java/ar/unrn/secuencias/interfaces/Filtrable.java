package ar.unrn.secuencias.interfaces;

import ar.unrn.secuencias.filtrator.Filtrator;

import java.util.Iterator;

public interface Filtrable<T> {

    /// Devuelve un nuevo Indexable aplicando el criterio
    Iterator<T> filtrar(Filtrator<T> criterio);
}

