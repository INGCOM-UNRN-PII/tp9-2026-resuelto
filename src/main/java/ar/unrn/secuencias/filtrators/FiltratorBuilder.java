package ar.unrn.secuencias.filtrators;

import ar.unrn.secuencias.interfaces.Filtrator;
import javax.annotation.Nullable;

/**
 * Provee una infraestructura base para la construcción fluida de criterios de filtrado.
 *
 * <p>Esta clase implementa la lógica común de composición lógica (AND, OR, NOT)
 * y el patrón de diseño Builder. Está diseñada para ser extendida por builders
 * específicos de dominio que definen sus propios criterios de comparación
 * accediendo directamente a sus miembros.</p>
 *
 * @param <T> El tipo de objeto sobre el cual se aplicarán los filtros.
 */
public class FiltratorBuilder<T> {

    /** 
     * El filtro acumulado hasta el momento en el proceso de construcción.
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
     * Combina el filtro acumulado con uno nuevo utilizando una operación lógica AND.
     *
     * @param otro El nuevo filtro a incorporar.
     * @return Esta instancia del builder.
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
     * @return El filtro complejo construido.
     */
    public Filtrator<T> build() {
        if (current == null) {
            return new Filtrator<T>() {
                @Override
                public boolean cumple(T elemento) {
                    return true;
                }

                @Override
                public String toString() {
                    return "TODOS";
                }
            };
        }
        return current;
    }
}
