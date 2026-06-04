package ar.unrn.secuencias.excepciones;

/**
 * Excepción lanzada cuando un elemento no cumple con las reglas de negocio o
 * precondiciones de la secuencia.
 * <p>
 * Para evitar esta excepción, valide que el elemento cumpla con los requisitos de la
 * secuencia antes de intentar realizar la operación.
 * </p>
 */
public class ElementoInvalidoException extends SecuenciaException {

    private static final long serialVersionUID = 1L;

    /**
     * Construye una nueva ElementoInvalidoException con el mensaje de detalle
     * especificado.
     *
     * @param mensaje el mensaje de detalle.
     */
    public ElementoInvalidoException(String mensaje) {
        super(mensaje);
    }

    /**
     * Construye una nueva ElementoInvalidoException con la causa especificada.
     *
     * @param cause la causa de la excepción.
     */
    public ElementoInvalidoException(Throwable cause) {
        super(cause);
    }

    /**
     * Construye una nueva ElementoInvalidoException con el mensaje de detalle y la causa
     * especificados.
     *
     * @param mensaje el mensaje de detalle.
     * @param cause   la causa de la excepción.
     */
    public ElementoInvalidoException(String mensaje, Throwable cause) {
        super(mensaje, cause);
    }

}
