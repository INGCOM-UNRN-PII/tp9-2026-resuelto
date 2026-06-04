package ar.unrn.secuencias.base.decorator.abstracto;

import ar.unrn.secuencias.interfaces.Indexable;

import java.util.Iterator;
import java.util.Objects;

/**
 * Decorador base para objetos {@link Indexable}.
 *
 * <p>Centraliza la delegacion de operaciones posicionales al motor decorado.
 * Las clases derivadas pueden agregar comportamiento sin duplicar esta logica.</p>
 *
 * @param <T> tipo de elemento almacenado.
 */
public abstract class IndexableDecorable<T> implements Indexable<T> {

    /**
     * Secuencia subyacente sobre la cual se delegan las operaciones.
     */
    protected Indexable<T> decorado;

    /**
     * Crea un decorador para la secuencia indicada.
     *
     * @param aDecorar secuencia base a decorar.
     *
     * @throws NullPointerException si aDecorar es null.
     */
    public IndexableDecorable(Indexable<T> aDecorar) {
        Objects.requireNonNull(aDecorar, "elementos no puede ser nulo.");
        this.decorado = aDecorar;
    }

    /**
     * Reemplaza el valor almacenado en el indice indicado.
     *
     * @param indice posicion a modificar.
     * @param valor  nuevo valor.
     */
    @Override
    public void modificar(int indice, T valor) {
        this.decorado.modificar(indice, valor);
    }

    /**
     * Obtiene el elemento en la posicion indicada.
     *
     * @param indice posicion a consultar.
     *
     * @return elemento en el indice solicitado.
     */
    @Override
    public T obtener(int indice) {
        return this.decorado.obtener(indice);
    }

    /**
     * Devuelve la cantidad de elementos logicos de la secuencia.
     *
     * @return largo actual.
     */
    @Override
    public int largo() {
        return this.decorado.largo();
    }

    /**
     * Proporciona un iterador sobre la secuencia decorada.
     *
     * @return iterador delegado del motor subyacente.
     */
    @Override
    public Iterator<T> iterator() {
        return this.decorado.iterator();
    }
}
