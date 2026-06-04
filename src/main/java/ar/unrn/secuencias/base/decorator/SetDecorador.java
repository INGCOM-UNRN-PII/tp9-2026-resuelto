package ar.unrn.secuencias.base.decorator;

import ar.unrn.secuencias.interfaces.Indexable;

/**
 * Decorador que garantiza la unicidad de elementos en una secuencia buscable.
 *
 * <p>Esta clase extiende {@link SecuenciaDecorator} para interceptar operaciones
 * de modificación y asegurar que no se inserten duplicados en la secuencia,
 * comportándose efectivamente como un conjunto (Set).</p>
 *
 * @param <T> El tipo de elementos en la secuencia.
 */
public class SetDecorador<T> extends SecuenciaDecorator<T> {

    /**
     * Crea un nuevo decorador de conjunto para la secuencia especificada.
     *
     * @param elementos la secuencia a decorar con restricciones de unicidad.
     */
    public SetDecorador(Indexable<T> elementos) {
        super(elementos);
    }

    /**
     * Agrega un elemento, verificando primero que no exista ya en la secuencia.
     *
     * @param valor elemento a agregar.
     *
     * @throws IllegalArgumentException si el valor ya existe.
     */
    @Override
    public void agregar(T valor) {
        if (this.contiene(valor)) {
            throw new IllegalArgumentException("Elemento duplicado");
        }
        super.agregar(valor);
    }

    /**
     * Reemplaza un elemento, verificando primero que el nuevo valor no exista ya en la
     * secuencia.
     *
     * @param indice índice a modificar.
     * @param valor  nuevo valor a insertar.
     *
     * @throws IllegalArgumentException si el valor ya existe en cualquier posición de la
     *                                  secuencia.
     */
    @Override
    public void modificar(int indice, T valor) {
        if (this.contiene(valor)) {
            throw new IllegalArgumentException("Elemento duplicado");
        }
        super.modificar(indice, valor);
    }
}
