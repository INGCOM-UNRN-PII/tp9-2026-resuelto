package ar.unrn.secuencias.base.decorator.abstracto;

import ar.unrn.secuencias.interfaces.Expandable;

/**
 * Clase base para decoradores de objetos {@link Expandable}.
 *
 * <p>Esta clase implementa el patrón Decorator, delegando las operaciones
 * de la interfaz {@code Expandable} al objeto decorado. Permite que otros
 * decoradores mantengan la capacidad de modificar el tamaño de la secuencia.</p>
 *
 * @param <T> El tipo de elementos en la secuencia.
 */
public abstract class ExpandableDecorable<T> extends IndexableDecorable<T> implements Expandable<T> {

    /**
     * El objeto expandable que está siendo decorado.
     */
    private final Expandable<T> decoradoExpandable;

    /**
     * Crea un nuevo decorador para la secuencia expandable especificada.
     *
     * @param aDecorar la secuencia expandable a decorar.
     * @throws NullPointerException si aDecorar es null.
     */
    @SuppressWarnings("unchecked")
    public ExpandableDecorable(Expandable<T> aDecorar) {
        super(aDecorar);
        this.decoradoExpandable = (Expandable<T>) aDecorar;
    }

    /**
     * Agrega un elemento al final de la secuencia decorada.
     *
     * @param valor elemento a agregar.
     */
    @Override
    public void agregar(T valor) {
        this.decoradoExpandable.agregar(valor);
    }

    /**
     * Remueve el elemento ubicado en la posicion indicada.
     *
     * @param indice indice a remover.
     *
     * @return elemento removido.
     */
    @Override
    public T remover(int indice) {
        return this.decoradoExpandable.remover(indice);
    }
}
