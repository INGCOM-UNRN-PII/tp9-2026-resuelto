package ar.unrn.secuencias.filtrators;

import ar.unrn.secuencias.interfaces.Filtrator;
import javax.annotation.Nullable;

/**
 * Provee una infraestructura base para la construcción fluida de criterios de filtrado.
 *
 * <p>Esta clase implementa la lógica común de composición lógica (AND, OR, NOT)
 * y el patrón de diseño Builder. Está diseñada para ser extendida por builders
 * específicos de dominio, actuando como la base de un <b>Template Method</b> para
 * la creación de predicados complejos.</p>
 *
 * @param <T> El tipo de objeto sobre el cual se aplicarán los filtros.
 */
public class FiltratorBuilder<T> {

    /** 
     * El filtro acumulado hasta el momento en el proceso de construcción.
     * Es {@code protected} para permitir que las subclases manipulen el estado
     * del builder directamente.
     */
    @Nullable
    protected Filtrator<T> current;

    /**
     * Constructor protegido para fomentar el uso de métodos de fábrica o herencia.
     */
    protected FiltratorBuilder() {
    }

    /**
     * Crea una nueva instancia de un builder genérico para el tipo especificado.
     *
     * @param <T> El tipo de objeto a filtrar.
     * @return Una nueva instancia vacía de {@code FiltratorBuilder}.
     */
    public static <T> FiltratorBuilder<T> create() {
        return new FiltratorBuilder<>();
    }

    /**
     * Agrega un criterio de igualdad al filtro acumulado mediante una operación AND.
     *
     * @param extractor El objeto encargado de obtener el valor del elemento.
     * @param valor     El valor de referencia para la comparación.
     * @param <V>       El tipo del valor a comparar.
     * @return Esta instancia del builder para permitir el encadenamiento.
     * @throws NullPointerException si el extractor es nulo.
     */
    public <V> FiltratorBuilder<T> igual(Extractor<T, V> extractor, V valor) {
        return and(new EqualFiltrator<>(extractor, valor));
    }

    /**
     * Agrega un criterio de "mayor que" al filtro acumulado mediante una operación AND.
     *
     * @param extractor El objeto encargado de obtener el valor del elemento.
     * @param valor     El valor de referencia (límite inferior exclusivo).
     * @param <V>       El tipo del valor, que debe implementar {@link Comparable}.
     * @return Esta instancia del builder para permitir el encadenamiento.
     * @throws NullPointerException si el extractor o el valor son nulos.
     */
    public <V extends Comparable<V>> FiltratorBuilder<T> mayor(Extractor<T, V> extractor, V valor) {
        return and(new GreaterFiltrator<>(extractor, valor));
    }

    /**
     * Agrega un criterio de "menor que" al filtro acumulado mediante una operación AND.
     *
     * @param extractor El objeto encargado de obtener el valor del elemento.
     * @param valor     El valor de referencia (límite superior exclusivo).
     * @param <V>       El tipo del valor, que debe implementar {@link Comparable}.
     * @return Esta instancia del builder para permitir el encadenamiento.
     * @throws NullPointerException si el extractor o el valor son nulos.
     */
    public <V extends Comparable<V>> FiltratorBuilder<T> menor(Extractor<T, V> extractor, V valor) {
        return and(new LessFiltrator<>(extractor, valor));
    }

    /**
     * Combina el filtro acumulado con uno nuevo utilizando una operación lógica AND.
     *
     * @param otro El nuevo filtro a incorporar.
     * @return Esta instancia del builder.
     * @throws NullPointerException si el filtro proporcionado es nulo.
     */
    public FiltratorBuilder<T> and(Filtrator<T> otro) {
        if (current == null) {
            current = otro;
        } else {
            current = new AndFiltrator<>(current, otro);
        }
        return this;
    }

    /**
     * Combina el filtro acumulado con uno nuevo utilizando una operación lógica OR.
     *
     * @param otro El nuevo filtro a incorporar.
     * @return Esta instancia del builder.
     * @throws NullPointerException si el filtro proporcionado es nulo.
     */
    public FiltratorBuilder<T> or(Filtrator<T> otro) {
        if (current == null) {
            current = otro;
        } else {
            current = new OrFiltrator<>(current, otro);
        }
        return this;
    }

    /**
     * Aplica una negación lógica (NOT) sobre el filtro acumulado hasta el momento.
     *
     * @return Esta instancia del builder.
     */
    public FiltratorBuilder<T> not() {
        if (current != null) {
            current = new NotFiltrator<>(current);
        }
        return this;
    }

    /**
     * Finaliza la construcción y retorna el objeto {@link Filtrator} resultante.
     *
     * <p>Si no se han agregado criterios al builder, este método retorna
     * un filtro neutro que siempre evalúa como {@code true}.</p>
     *
     * @return El filtro complejo construido.
     */
    public Filtrator<T> build() {
        if (current == null) {
            return new Filtrator<T>() {
                @Override
                public boolean cumple(T elemento) {
                    return true;
                }
            };
        }
        return current;
    }
}
