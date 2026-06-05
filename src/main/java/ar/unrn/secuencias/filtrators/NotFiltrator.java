package ar.unrn.secuencias.filtrators;


import ar.unrn.secuencias.interfaces.Filtrator;

/**
 * Un Filtrator que aplica la operación lógica NOT sobre un Filtrator.
 *
 * @param <T> El tipo de los elementos a filtrar.
 */
public class NotFiltrator<T> implements Filtrator<T> {

    private final Filtrator<T> filtro;

    /**
     * Crea un NotFiltrator.
     *
     * @param filtro El filtro a negar.
     *
     * @throws NullPointerException si el filtro es null.
     */
    public NotFiltrator(Filtrator<T> filtro) {
        if (filtro == null) {
            throw new NullPointerException("El filtro no puede ser null.");
        }
        this.filtro = filtro;
    }

    /**
     * Verifica si el elemento NO cumple la condición (NOT lógico).
     *
     * @param elemento El elemento a evaluar.
     *
     * @return true si el elemento no cumple la condición, false en caso contrario.
     */
    @Override
    public boolean cumple(T elemento) {
        return !filtro.cumple(elemento);
    }

    @Override
    public String toString() {
        return "NOT (" + filtro.toString() + ")";
    }
}
