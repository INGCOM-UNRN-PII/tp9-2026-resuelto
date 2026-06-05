package ar.unrn.secuencias.filtrators;


import ar.unrn.secuencias.interfaces.Filtrator;

/**
 * Un Filtrator que aplica la operación lógica OR sobre dos Filtrators.
 *
 * @param <T> El tipo de los elementos a filtrar.
 */
public class OrFiltrator<T> implements Filtrator<T> {

    private final Filtrator<T> filtro1;
    private final Filtrator<T> filtro2;

    /**
     * Crea un OrFiltrator.
     *
     * @param filtro1 El primer filtro.
     * @param filtro2 El segundo filtro.
     *
     * @throws NullPointerException si alguno de los filtros es null.
     */
    public OrFiltrator(Filtrator<T> filtro1, Filtrator<T> filtro2) {
        if (filtro1 == null || filtro2 == null) {
            throw new NullPointerException("Los filtros no pueden ser null.");
        }
        this.filtro1 = filtro1;
        this.filtro2 = filtro2;
    }

    /**
     * Verifica si el elemento cumple al menos una de las condiciones (OR lógico).
     *
     * @param elemento El elemento a evaluar.
     *
     * @return true si el elemento cumple alguna de las condiciones, false en caso
     * contrario.
     */
    @Override
    public boolean cumple(T elemento) {
        return filtro1.cumple(elemento) || filtro2.cumple(elemento);
    }

    @Override
    public String toString() {
        return "(" + filtro1.toString() + " OR " + filtro2.toString() + ")";
    }
}
