package ar.unrn.secuencias.base.decorator;

import ar.unrn.secuencias.base.decorator.abstracto.IndexableDecorable;
import ar.unrn.secuencias.interfaces.Buscable;
import ar.unrn.secuencias.interfaces.Expandable;
import ar.unrn.secuencias.interfaces.Filtrator;
import ar.unrn.secuencias.interfaces.Indexable;

/**
 * Decorador base que consolida las capacidades de búsqueda y expansión. Delega todas las
 * operaciones al motor decorado, asegurando que se mantengan todos los contratos de la
 * secuencia.
 *
 * @param <T> el tipo de elementos.
 */
public abstract class SecuenciaDecorator<T> extends IndexableDecorable<T> implements Buscable<T>, Expandable<T> {

    /**
     * Referencia al contrato de busqueda del objeto decorado.
     */
    protected Buscable<T> buscable;

    /**
     * Referencia al contrato de expansion del objeto decorado.
     */
    protected Expandable<T> expandable;

    /**
     * Crea un decorador para una secuencia indexable con soporte de busqueda y
     * expansion.
     *
     * @param decorado secuencia base a decorar.
     *
     * @throws NullPointerException     si decorado es null.
     * @throws IllegalArgumentException si decorado no implementa Buscable o Expandable.
     */
    @SuppressWarnings("unchecked")
    public SecuenciaDecorator(Indexable<T> decorado) {
        super(decorado);
        if (!(decorado instanceof Buscable) || !(decorado instanceof Expandable)) {
            throw new IllegalArgumentException("El motor decorado debe implementar " +
                    "Buscable y Expandable");
        }
        this.buscable = (Buscable<T>) decorado;
        this.expandable = (Expandable<T>) decorado;
    }

    /**
     * Indica si la secuencia contiene una ocurrencia del elemento indicado.
     *
     * @param elemento elemento a buscar.
     *
     * @return true si existe al menos una ocurrencia; false en caso contrario.
     */
    @Override
    public boolean contiene(T elemento) {
        return buscable.contiene(elemento);
    }

    /**
     * Indica si existe al menos un elemento que cumpla el criterio recibido.
     *
     * @param criterio criterio de evaluacion.
     *
     * @return true si hay coincidencias; false en caso contrario.
     */
    @Override
    public boolean contiene(Filtrator<T> criterio) {
        return buscable.contiene(criterio);
    }

    /**
     * Devuelve el primer indice donde aparece el elemento indicado.
     *
     * @param elemento elemento a buscar.
     *
     * @return indice de la primera ocurrencia, o -1 si no existe.
     */
    @Override
    public int indiceDe(T elemento) {
        return buscable.indiceDe(elemento);
    }

    /**
     * Devuelve el primer indice cuyo elemento cumple el criterio.
     *
     * @param criterio criterio de evaluacion.
     *
     * @return primer indice coincidente, o -1 si no existe.
     */
    @Override
    public int indiceDe(Filtrator<T> criterio) {
        return buscable.indiceDe(criterio);
    }

    /**
     * Devuelve el ultimo indice donde aparece el elemento indicado.
     *
     * @param elemento elemento a buscar.
     *
     * @return ultimo indice de ocurrencia, o -1 si no existe.
     */
    @Override
    public int ultimoIndiceDe(T elemento) {
        return buscable.ultimoIndiceDe(elemento);
    }

    /**
     * Devuelve el ultimo indice cuyo elemento cumple el criterio.
     *
     * @param criterio criterio de evaluacion.
     *
     * @return ultimo indice coincidente, o -1 si no existe.
     */
    @Override
    public int ultimoIndiceDe(Filtrator<T> criterio) {
        return buscable.ultimoIndiceDe(criterio);
    }

    /**
     * Cuenta cuantos elementos cumplen el criterio recibido.
     *
     * @param criterio criterio de evaluacion.
     *
     * @return cantidad de coincidencias.
     */
    @Override
    public int cuantosCoinciden(Filtrator<T> criterio) {
        return buscable.cuantosCoinciden(criterio);
    }

    /**
     * Devuelve un iterable con los elementos que cumplen el criterio.
     *
     * @param criterio criterio de evaluacion.
     *
     * @return iterable de elementos coincidentes.
     */
    @Override
    public Iterable<T> coincidencias(Filtrator<T> criterio) {
        return buscable.coincidencias(criterio);
    }

    /**
     * Agrega un nuevo elemento al final de la secuencia.
     *
     * @param valor elemento a agregar.
     */
    @Override
    public void agregar(T valor) {
        expandable.agregar(valor);
    }

    /**
     * Remueve y devuelve el elemento ubicado en el indice indicado.
     *
     * @param indice posicion a remover.
     *
     * @return elemento removido.
     */
    @Override
    public T remover(int indice) {
        return expandable.remover(indice);
    }
}
