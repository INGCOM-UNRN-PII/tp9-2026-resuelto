package ar.unrn.secuencias.base.decorator;

import ar.unrn.secuencias.interfaces.Buscable;
import ar.unrn.secuencias.interfaces.Expandable;
import ar.unrn.secuencias.interfaces.Filtrator;
import ar.unrn.secuencias.interfaces.Indexable;

/**
 * Decorador base que consolida las capacidades de búsqueda y expansión.
 * Delegua todas las operaciones al motor decorado, asegurando que se mantengan
 * todos los contratos de la secuencia.
 *
 * @param <T> el tipo de elementos.
 */
public abstract class SecuenciaDecorator<T> extends IndexableDecorable<T> implements Buscable<T>, Expandable<T> {

    protected Buscable<T> buscable;
    protected Expandable<T> expandable;

    @SuppressWarnings("unchecked")
    public SecuenciaDecorator(Indexable<T> decorado) {
        super(decorado);
        if (!(decorado instanceof Buscable) || !(decorado instanceof Expandable)) {
            throw new IllegalArgumentException("El motor decorado debe implementar Buscable y Expandable");
        }
        this.buscable = (Buscable<T>) decorado;
        this.expandable = (Expandable<T>) decorado;
    }

    @Override
    public boolean contiene(T elemento) {
        return buscable.contiene(elemento);
    }

    @Override
    public boolean contiene(Filtrator<T> criterio) {
        return buscable.contiene(criterio);
    }

    @Override
    public int indiceDe(T elemento) {
        return buscable.indiceDe(elemento);
    }

    @Override
    public int indiceDe(Filtrator<T> criterio) {
        return buscable.indiceDe(criterio);
    }

    @Override
    public int ultimoIndiceDe(T elemento) {
        return buscable.ultimoIndiceDe(elemento);
    }

    @Override
    public int ultimoIndiceDe(Filtrator<T> criterio) {
        return buscable.ultimoIndiceDe(criterio);
    }

    @Override
    public int cuantosCoinciden(Filtrator<T> criterio) {
        return buscable.cuantosCoinciden(criterio);
    }

    @Override
    public Iterable<T> coincidencias(Filtrator<T> criterio) {
        return buscable.coincidencias(criterio);
    }

    @Override
    public void agregar(T valor) {
        expandable.agregar(valor);
    }

    @Override
    public T remover(int indice) {
        return expandable.remover(indice);
    }
}
