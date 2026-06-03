package ar.unrn.secuencias;

import ar.unrn.secuencias.interfaces.Indexable;

import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Implementación de Indexable respaldada por una lista nativa.
 * @param <T> el tipo de elementos
 * @deprecated usar ArregloDinamico
 */
public class ListaIndexable<T> implements Indexable<T>, Iterable<T> {
    private final List<T> elementos;
    
    /**
     * Construye una lista vacía.
     */
    public ListaIndexable() {
        this.elementos = new ArrayList<>();
    }
    
    /**
     * Construye una lista a partir de una lista nativa existente.
     * @param lista la lista de elementos
     */
    public ListaIndexable(List<T> lista) {
        this.elementos = new ArrayList<>();
        for (T elemento : lista) {
            this.elementos.add(elemento);
        }
    }
    
    /**
     * Agrega un elemento al final de la lista.
     * @param elemento el elemento a agregar
     */
    public void agregar(T elemento) {
        this.elementos.add(elemento);
    }

    @Override
    public void modificar(int indice, T valor) {
        this.elementos.set(indice, valor);
    }

    @Override
    public T obtener(int indice) {
        return this.elementos.get(indice);
    }
    
    @Override
    public int largo() {
        return this.elementos.size();
    }
    
    public boolean estaVacia() {
        return this.elementos.isEmpty();
    }
    
    @Override
    public Iterator<T> iterator() {
        return Collections.unmodifiableList(this.elementos).iterator();
    }
}
