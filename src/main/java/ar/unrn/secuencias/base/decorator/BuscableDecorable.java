package ar.unrn.secuencias.base.decorator;

import ar.unrn.secuencias.interfaces.Buscable;
import ar.unrn.secuencias.interfaces.Filtrator;

import java.util.Iterator;
import java.util.Objects;

/**
 * Clase base para decoradores de objetos {@link Buscable}.
 *
 * <p>Esta clase implementa el patrón Decorator, delegando todas las operaciones
 * de la interfaz {@code Buscable} al objeto decorado. Sirve como punto de extensión
 * para añadir comportamiento adicional a secuencias buscables sin modificar
 * su implementación original.</p>
 *
 * @param <T> El tipo de elementos en la secuencia decorada.
 */
public class BuscableDecorable<T> implements Buscable<T> {

    /**
     * El objeto buscable que está siendo decorado.
     */
    private Buscable<T> decorado;

    /**
     * Crea un nuevo decorador para la secuencia buscable especificada.
     *
     * @param aDecorar la secuencia buscable a la cual añadir comportamiento.
     * @throws NullPointerException si aDecorar es null.
     */
    public BuscableDecorable(Buscable<T> aDecorar) {
        Objects.requireNonNull(aDecorar, "elementos no puede ser nulo.");
        this.decorado = aDecorar;
    }

    @Override
    public void modificar(int indice, T valor) {
        this.decorado.modificar(indice, valor);
    }

    @Override
    public T obtener(int indice) {
        return this.decorado.obtener(indice);
    }

    @Override
    public int largo() {
        return this.decorado.largo();
    }

    @Override
    public boolean contiene(T elemento) {
        return this.decorado.contiene(elemento);
    }

    @Override
    public boolean contiene(Filtrator<T> criterio) {
        return this.decorado.contiene(criterio);
    }

    @Override
    public int indiceDe(T elemento) {
        return this.decorado.indiceDe(elemento);
    }

    @Override
    public int indiceDe(Filtrator<T> criterio) {
        return this.decorado.indiceDe( criterio);
    }


    @Override
    public int ultimoIndiceDe(T elemento) {
        return this.decorado.ultimoIndiceDe(elemento);
    }

    @Override
    public int ultimoIndiceDe(Filtrator<T> criterio) {
        return this.decorado.ultimoIndiceDe(criterio);
    }

    @Override
    public int coincidencias(Filtrator<T> criterio) {
        return this.decorado.coincidencias(criterio);
    }

    @Override
    public Iterator<T> iterator() {
        return this.decorado.iterator();
    }
}
