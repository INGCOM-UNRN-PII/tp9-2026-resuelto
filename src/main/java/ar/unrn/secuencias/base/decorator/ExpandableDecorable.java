package ar.unrn.secuencias.base.decorator;

import ar.unrn.secuencias.interfaces.Expandable;
import ar.unrn.secuencias.interfaces.Indexable;

/**
 * Clase base para decoradores de objetos {@link Expandable}.
 *
 * <p>Esta clase implementa el patrón Decorator, delegando las operaciones
 * de la interfaz {@code Expandable} al objeto decorado. Permite que otros
 * decoradores mantengan la capacidad de modificar el tamaño de la secuencia.</p>
 *
 * @param <T> El tipo de elementos en la secuencia.
 */
public class ExpandableDecorable<T> extends IndexableDecorable<T> implements Expandable<T> {

    /**
     * El objeto expandable que está siendo decorado.
     */
    private final Expandable<T> decoradoExpandable;

    /**
     * Crea un nuevo decorador para la secuencia expandable especificada.
     *
     * @param aDecorar la secuencia expandable a decorar.
     * @throws IllegalArgumentException si aDecorar no implementa Expandable.
     */
    @SuppressWarnings("unchecked")
    public ExpandableDecorable(Indexable<T> aDecorar) {
        super(aDecorar);
        if (!(aDecorar instanceof Expandable)) {
            throw new IllegalArgumentException("El objeto decorado debe implementar Expandable");
        }
        this.decoradoExpandable = (Expandable<T>) aDecorar;
    }

    @Override
    public void agregar(T valor) {
        this.decoradoExpandable.agregar(valor);
    }

    @Override
    public T remover(int indice) {
        return this.decoradoExpandable.remover(indice);
    }
}
