package ar.unrn.agenda.patrones.adapter;

import ar.unrn.secuencias.interfaces.Buscable;
import ar.unrn.secuencias.interfaces.Expandable;
import ar.unrn.secuencias.interfaces.Filtrator;
import ar.unrn.secuencias.interfaces.Indexable;
import ar.unrn.secuencias.interfaces.Ordenable;

import java.util.Comparator;
import java.util.Iterator;

/**
 * Adaptador de objetos que permite unificar las interfaces de secuencias en un
 * {@link Repositorio}. Implementa el patrón Adapter para desacoplar la Agenda de las
 * implementaciones concretas.
 *
 * <p>Este adaptador requiere que el objeto adaptado implemente todas las interfaces
 * requeridas por el Repositorio (Indexable, Buscable, Ordenable, Expandable).</p>
 *
 * @param <T> el tipo de elementos almacenados.
 */
public class RepositorioAdapter<T> implements Repositorio<T> {

    private final Indexable<T> motor;
    private final Buscable<T> buscable;
    private final Ordenable<T> ordenable;
    private final Expandable<T> expandable;

    /**
     * Crea un adaptador asumiendo que el motor implementa todos los contratos
     * necesarios.
     *
     * @param motor el objeto que implementa las interfaces de secuencia.
     *
     * @throws IllegalArgumentException si el motor no implementa alguna interfaz
     *                                  requerida.
     */
    @SuppressWarnings("unchecked")
    public RepositorioAdapter(Indexable<T> motor) {
        if (!(motor instanceof Buscable) || !(motor instanceof Ordenable) || !(motor instanceof Expandable)) {
            throw new IllegalArgumentException("El motor debe implementar Buscable, " +
                    "Ordenable y Expandable.");
        }
        this.motor = motor;
        this.buscable = (Buscable<T>) motor;
        this.ordenable = (Ordenable<T>) motor;
        this.expandable = (Expandable<T>) motor;
    }

    @Override
    public void modificar(int indice, T valor) {
        this.motor.modificar(indice, valor);
    }

    @Override
    public T obtener(int indice) {
        return this.motor.obtener(indice);
    }

    @Override
    public int largo() {
        return this.motor.largo();
    }

    @Override
    public boolean contiene(T elemento) {
        return this.buscable.contiene(elemento);
    }

    @Override
    public boolean contiene(Filtrator<T> criterio) {
        return this.buscable.contiene(criterio);
    }

    @Override
    public int indiceDe(T elemento) {
        return this.buscable.indiceDe(elemento);
    }

    @Override
    public int indiceDe(Filtrator<T> criterio) {
        return this.buscable.indiceDe(criterio);
    }

    @Override
    public int ultimoIndiceDe(T elemento) {
        return this.buscable.ultimoIndiceDe(elemento);
    }

    @Override
    public int ultimoIndiceDe(Filtrator<T> criterio) {
        return this.buscable.ultimoIndiceDe(criterio);
    }

    @Override
    public Iterable<T> coincidencias(Filtrator<T> criterio) {
        return this.buscable.coincidencias(criterio);
    }

    @Override
    public int cuantosCoinciden(Filtrator<T> criterio) {
        return this.buscable.cuantosCoinciden(criterio);
    }

    @Override
    public Iterable<T> ordenadoPor(Comparator<T> comparador) {
        return this.ordenable.ordenadoPor(comparador);
    }

    @Override
    public void agregar(T valor) {
        this.expandable.agregar(valor);
    }

    @Override
    public T remover(int indice) {
        return this.expandable.remover(indice);
    }

    @Override
    public Iterator<T> iterator() {
        return this.motor.iterator();
    }
}
