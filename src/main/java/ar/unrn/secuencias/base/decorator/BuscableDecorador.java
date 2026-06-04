package ar.unrn.secuencias.base.decorator;

import ar.unrn.secuencias.base.decorator.abstracto.IndexableDecorable;
import ar.unrn.secuencias.interfaces.Buscable;
import ar.unrn.secuencias.interfaces.Filtrator;
import ar.unrn.secuencias.interfaces.Indexable;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Clase base para decoradores de objetos {@link Buscable}.
 *
 * <p>Esta clase implementa el patrón Decorator y aporta la lógica de búsqueda
 * definida por {@code Buscable} utilizando únicamente las operaciones de
 * {@link Indexable}. Sirve como punto de extensión para añadir comportamiento
 * adicional sin duplicar algoritmos de búsqueda.</p>
 *
 * @param <T> El tipo de elementos en la secuencia decorada.
 */
public class BuscableDecorador<T> extends IndexableDecorable<T> implements Buscable<T> {

    /**
     * Crea un nuevo decorador para la secuencia buscable especificada.
     *
     * @param aDecorar la secuencia indexable a la cual añadir comportamiento.
     *
     * @throws NullPointerException si aDecorar es null.
     */
    public BuscableDecorador(Indexable<T> aDecorar) {
        super(aDecorar);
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
        return this.indiceDe(elemento) != -1;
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
        return this.indiceDe(criterio) != -1;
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
        for (int indice = 0; indice < this.largo(); indice++) {
            if (Objects.equals(this.obtener(indice), elemento)) {
                return indice;
            }
        }
        return -1;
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
        Objects.requireNonNull(criterio, "criterio no puede ser null.");
        for (int indice = 0; indice < this.largo(); indice++) {
            if (criterio.cumple(this.obtener(indice))) {
                return indice;
            }
        }
        return -1;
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
        for (int indice = this.largo() - 1; indice >= 0; indice--) {
            if (Objects.equals(this.obtener(indice), elemento)) {
                return indice;
            }
        }
        return -1;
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
        Objects.requireNonNull(criterio, "criterio no puede ser null.");
        for (int indice = this.largo() - 1; indice >= 0; indice--) {
            if (criterio.cumple(this.obtener(indice))) {
                return indice;
            }
        }
        return -1;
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
        Objects.requireNonNull(criterio, "criterio no puede ser null.");
        return new Iterable<T>() {
            @Override
            public Iterator<T> iterator() {
                return new Iterator<T>() {
                    private int indice = 0;
                    private boolean listo;
                    private T proximo;

                    @Override
                    public boolean hasNext() {
                        if (this.listo) {
                            return true;
                        }
                        while (this.indice < BuscableDecorador.this.largo()) {
                            T candidato = BuscableDecorador.this.obtener(this.indice++);
                            if (criterio.cumple(candidato)) {
                                this.proximo = candidato;
                                this.listo = true;
                                return true;
                            }
                        }
                        return false;
                    }

                    @Override
                    public T next() {
                        if (!this.hasNext()) {
                            throw new NoSuchElementException("No hay más coincidencias.");
                        }
                        this.listo = false;
                        return this.proximo;
                    }
                };
            }
        };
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
        Objects.requireNonNull(criterio, "criterio no puede ser null.");
        int cantidad = 0;
        for (int indice = 0; indice < this.largo(); indice++) {
            if (criterio.cumple(this.obtener(indice))) {
                cantidad++;
            }
        }
        return cantidad;
    }
}
