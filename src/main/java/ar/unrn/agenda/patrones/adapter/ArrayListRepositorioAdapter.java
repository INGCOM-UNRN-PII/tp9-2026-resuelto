package ar.unrn.agenda.patrones.adapter;

import ar.unrn.secuencias.interfaces.Filtrator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/**
 * Adaptador que permite utilizar un {@link java.util.ArrayList} como
 * {@link Repositorio}. Demuestra la flexibilidad de la arquitectura al permitir
 * intercambiar el motor de secuencias por implementaciones de la biblioteca estándar de
 * Java.
 *
 * @param <T> el tipo de elementos almacenados.
 */
public class ArrayListRepositorioAdapter<T> implements Repositorio<T> {

    /**
     * Lista interna que actúa como motor de almacenamiento.
     */
    private final List<T> lista;

    /**
     * Crea un adaptador con una nueva lista vacía.
     */
    public ArrayListRepositorioAdapter() {
        this.lista = new ArrayList<>();
    }

    @Override
    public void agregar(T valor) {
        this.lista.add(valor);
    }

    @Override
    public T remover(int indice) {
        return this.lista.remove(indice);
    }

    @Override
    public void modificar(int indice, T valor) {
        this.lista.set(indice, valor);
    }

    @Override
    public T obtener(int indice) {
        return this.lista.get(indice);
    }

    @Override
    public int largo() {
        return this.lista.size();
    }

    @Override
    public boolean contiene(T elemento) {
        return this.lista.contains(elemento);
    }

    @Override
    public boolean contiene(Filtrator<T> criterio) {
        return this.indiceDe(criterio) != -1;
    }

    @Override
    public int indiceDe(T elemento) {
        return this.lista.indexOf(elemento);
    }

    @Override
    public int indiceDe(Filtrator<T> criterio) {
        int i = 0;
        for (T elemento : lista) {
            if (criterio.cumple(elemento)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override
    public int ultimoIndiceDe(T elemento) {
        return this.lista.lastIndexOf(elemento);
    }

    @Override
    public int ultimoIndiceDe(Filtrator<T> criterio) {
        for (int i = lista.size() - 1; i >= 0; i--) {
            if (criterio.cumple(lista.get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public Iterable<T> coincidencias(Filtrator<T> criterio) {
        return new Iterable<T>() {
            @Override
            public Iterator<T> iterator() {
                return new Iterator<T>() {
                    private int actual = 0;
                    private T proximo = buscarSiguiente();

                    @javax.annotation.Nullable
                    private T buscarSiguiente() {
                        while (actual < lista.size()) {
                            T elem = lista.get(actual++);
                            if (criterio.cumple(elem)) {
                                return elem;
                            }
                        }
                        return null;
                    }

                    @Override
                    public boolean hasNext() {
                        return proximo != null;
                    }

                    @Override
                    public T next() {
                        if (!hasNext()) {
                            throw new java.util.NoSuchElementException();
                        }
                        T retorno = proximo;
                        proximo = buscarSiguiente();
                        return retorno;
                    }
                };
            }
        };
    }

    @Override
    public int cuantosCoinciden(Filtrator<T> criterio) {
        int contador = 0;
        for (T elemento : lista) {
            if (criterio.cumple(elemento)) {
                contador++;
            }
        }
        return contador;
    }

    @Override
    public Iterable<T> ordenadoPor(Comparator<T> comparador) {
        // Creamos una copia para no alterar el orden de la lista original (según
        // contrato)
        List<T> copia = new ArrayList<>(this.lista);
        Collections.sort(copia, comparador);
        return copia;
    }

    @Override
    public Iterator<T> iterator() {
        return this.lista.iterator();
    }
}
