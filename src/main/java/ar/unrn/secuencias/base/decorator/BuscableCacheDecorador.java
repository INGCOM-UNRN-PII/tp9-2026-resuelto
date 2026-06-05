package ar.unrn.secuencias.base.decorator;

import ar.unrn.secuencias.base.ArregloDinamico;
import ar.unrn.secuencias.interfaces.Buscable;
import ar.unrn.secuencias.interfaces.Filtrator;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * Decorador buscable que cachea resultados de {@link #coincidencias(Filtrator)}.
 *
 * <p>El cache se indexa por el criterio recibido y se invalida al modificar
 * la secuencia a través de este decorador.</p>
 *
 * @param <T> tipo de elemento almacenado.
 */
public class BuscableCacheDecorador<T> extends BuscableDecorador<T> {

    /**
     * Cache por criterio de búsqueda.
     */
    private final Map<Filtrator<T>, ArregloDinamico<T>> cache;

    /**
     * Crea un decorador cacheado para la secuencia buscable indicada.
     *
     * @param aDecorar secuencia base a decorar.
     */
    public BuscableCacheDecorador(Buscable<T> aDecorar) {
        super(aDecorar);
        this.cache = new HashMap<>();
    }

    /**
     * Reemplaza un elemento e invalida resultados cacheados.
     *
     * @param indice posición a modificar.
     * @param valor nuevo valor.
     */
    @Override
    public void modificar(int indice, T valor) {
        super.modificar(indice, valor);
        this.cache.clear();
    }

    /**
     * Devuelve coincidencias para un criterio, reusando cache cuando existe.
     *
     * @param criterio criterio de evaluacion.
     *
     * @return iterable con las coincidencias del criterio.
     */
    @Override
    public Iterable<T> coincidencias(Filtrator<T> criterio) {
        ArregloDinamico<T> coincidencias = this.cache.get(criterio);
        if (coincidencias == null) {
            coincidencias = new ArregloDinamico<>();
            for (T elemento : super.coincidencias(criterio)) {
                coincidencias.agregar(elemento);
            }
            this.cache.put(criterio, coincidencias);
        }
        ArregloDinamico<T> resultados = coincidencias;
        return new Iterable<T>() {
            @Override
            public Iterator<T> iterator() {
                return resultados.iterator();
            }
        };
    }
}
