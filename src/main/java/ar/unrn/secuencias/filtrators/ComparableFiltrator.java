package ar.unrn.secuencias.filtrators;

import ar.unrn.secuencias.interfaces.Filtrator;

/**
 * Un Filtrator diseñado para operar directamente sobre elementos que son comparables.
 *
 * <p>Provee una estructura base y métodos de fábrica estáticos para construir
 * criterios de comparación estándar (mayor que, menor que, igual a) de manera puramente
 * orientada a objetos, utilizando clases anónimas.</p>
 *
 * @param <T> El tipo del elemento a filtrar, que debe implementar {@link Comparable}.
 */
public abstract class ComparableFiltrator<T extends Comparable<? super T>>
        implements Filtrator<T> {

    /**
     * El valor con el cual se compararán los elementos.
     */
    protected final T valorReferencia;

    /**
     * Construye la base del filtrador comparable.
     *
     * @param valorReferencia El valor de referencia para la comparación. No debe ser
     *                        nulo.
     *
     * @throws NullPointerException si el valor de referencia es nulo.
     */
    protected ComparableFiltrator(T valorReferencia) {
        if (valorReferencia == null) {
            throw new NullPointerException("El valor de referencia no puede ser nulo.");
        }
        this.valorReferencia = valorReferencia;
    }

    /**
     * Crea un filtrador que evalúa si un elemento es estrictamente mayor que el valor de
     * referencia.
     *
     * @param valor El valor de referencia (límite inferior exclusivo).
     * @param <T>   El tipo comparable.
     *
     * @return Un nuevo {@link Filtrator}.
     */
    public static <T extends Comparable<? super T>> Filtrator<T> mayorQue(final T valor) {
        return new ComparableFiltrator<T>(valor) {
            @Override
            public boolean cumple(T elemento) {
                return elemento != null && elemento.compareTo(this.valorReferencia) > 0;
            }

            @Override
            public String toString() {
                return "> " + this.valorReferencia;
            }
        };
    }

    /**
     * Crea un filtrador que evalúa si un elemento es estrictamente menor que el valor de referencia.
     *
     * @param valor El valor de referencia (límite superior exclusivo).
     * @param <T>   El tipo comparable.
     * @return Un nuevo {@link Filtrator}.
     */
    public static <T extends Comparable<? super T>> Filtrator<T> menorQue(final T valor) {
        return new ComparableFiltrator<T>(valor) {
            @Override
            public boolean cumple(T elemento) {
                return elemento != null && elemento.compareTo(this.valorReferencia) < 0;
            }

            @Override
            public String toString() {
                return "< " + this.valorReferencia;
            }
        };
    }

    /**
     * Crea un filtrador que evalúa si un elemento es comparativamente igual al valor de referencia.
     *
     * @param valor El valor de referencia.
     * @param <T>   El tipo comparable.
     * @return Un nuevo {@link Filtrator}.
     */
    public static <T extends Comparable<? super T>> Filtrator<T> igualA(final T valor) {
        return new ComparableFiltrator<T>(valor) {
            @Override
            public boolean cumple(T elemento) {
                return elemento != null && elemento.compareTo(this.valorReferencia) == 0;
            }

            @Override
            public String toString() {
                return "== " + this.valorReferencia;
            }
        };
    }
}
