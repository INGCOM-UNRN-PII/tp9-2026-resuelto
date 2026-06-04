package ar.unrn.secuencias.excepciones;

/**
 * Excepción lanzada cuando se intenta agregar un elemento a una secuencia que ha
 * alcanzado su capacidad máxima.
 * <p>
 * Para evitar esta excepción, verifique si hay espacio disponible antes de agregar
 * elementos, por ejemplo, comparando el tamaño actual con el límite máximo permitido.
 * </p>
 */
public class CapacidadExcedidaException extends SecuenciaException {

    private static final long serialVersionUID = 1L;

    /**
     * Construye una nueva CapacidadExcedidaException con el mensaje de detalle
     * especificado.
     *
     * @param mensaje el mensaje de detalle.
     */
    public CapacidadExcedidaException(String mensaje) {
        super(mensaje);
    }

    /**
     * Construye una nueva CapacidadExcedidaException con la causa especificada.
     *
     * @param cause la causa de la excepción.
     */
    public CapacidadExcedidaException(Throwable cause) {
        super(cause);
    }

    /**
     * Construye una nueva CapacidadExcedidaException con el mensaje de detalle y la
     * causa especificados.
     *
     * @param mensaje el mensaje de detalle.
     * @param cause   la causa de la excepción.
     */
    public CapacidadExcedidaException(String mensaje, Throwable cause) {
        super(mensaje, cause);
    }
}
