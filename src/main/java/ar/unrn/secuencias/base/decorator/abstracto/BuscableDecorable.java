package ar.unrn.secuencias.base.decorator.abstracto;

import ar.unrn.secuencias.interfaces.Buscable;
import ar.unrn.secuencias.interfaces.Filtrator;

/**
 * Clase base para decoradores de objetos {@link Buscable}.
 *
 * <p>Esta clase implementa el patrón Decorator, delegando todas las operaciones
 * de la interfaz {@code Buscable} al objeto decorado. Sirve como punto de extensión para
 * añadir comportamiento adicional a secuencias buscables sin modificar su implementación
 * original.</p>
 *
 * @param <T> El tipo de elementos en la secuencia decorada.
 */
public class BuscableDecorable<T> extends IndexableDecorable<T> implements Buscable<T> {

    /**
     * El objeto buscable que está siendo decorado.
     * Guardamos una referencia con el tipo especializado para evitar los casts.
     */
    private Buscable<T> decoradoBuscable;

    /**
     * Crea un nuevo decorador para la secuencia buscable especificada.
     *
     * @param aDecorar la secuencia buscable a la cual añadir comportamiento.
     *
     * @throws NullPointerException si aDecorar es null.
     */
    public BuscableDecorable(Buscable<T> aDecorar) {
        super(aDecorar);
        decoradoBuscable = aDecorar;
    }

    /**
     * Indica si existe al menos una ocurrencia del elemento dado.
     *
     * @param elemento elemento a buscar.
     *
     * @return true cuando el elemento existe en la secuencia.
     */
    @Override
    public boolean contiene(T elemento) {
        return this.decoradoBuscable.contiene(elemento);
    }

    /**
     * Indica si existe al menos un elemento que cumple el criterio.
     *
     * @param criterio criterio de evaluacion.
     *
     * @return true cuando existe una coincidencia.
     */
    @Override
    public boolean contiene(Filtrator<T> criterio) {
        return this.decoradoBuscable.contiene(criterio);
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
        return this.decoradoBuscable.indiceDe(elemento);
    }

    /**
     * Devuelve el primer indice cuyo elemento cumple el criterio.
     *
     * @param criterio criterio de evaluacion.
     *
     * @return primer indice coincidente, o -1 si no hay coincidencias.
     */
    @Override
    public int indiceDe(Filtrator<T> criterio) {
        return this.decoradoBuscable.indiceDe(criterio);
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
        return this.decoradoBuscable.ultimoIndiceDe(elemento);
    }

    /**
     * Devuelve el ultimo indice cuyo elemento cumple el criterio.
     *
     * @param criterio criterio de evaluacion.
     *
     * @return ultimo indice coincidente, o -1 si no hay coincidencias.
     */
    @Override
    public int ultimoIndiceDe(Filtrator<T> criterio) {
        return this.decoradoBuscable.ultimoIndiceDe(criterio);
    }

    /**
     * Devuelve todas las coincidencias de la secuencia para el criterio dado.
     *
     * @param criterio criterio de evaluacion.
     *
     * @return iterable con los elementos coincidentes.
     */
    @Override
    public Iterable<T> coincidencias(Filtrator<T> criterio) {
        return this.decoradoBuscable.coincidencias(criterio);
    }

    /**
     * Cuenta la cantidad de elementos que cumplen el criterio recibido.
     *
     * @param criterio criterio de evaluacion.
     *
     * @return cantidad de coincidencias.
     */
    @Override
    public int cuantosCoinciden(Filtrator<T> criterio) {
        return this.decoradoBuscable.cuantosCoinciden(criterio);
    }
}
