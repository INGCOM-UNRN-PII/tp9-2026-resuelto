package ar.unrn.secuencias.excepciones;

/**
 * Excepción base para todas las excepciones relacionadas con secuencias.
 * <p>
 * Para evitar esta excepción, asegúrese de cumplir con las precondiciones de las
 * operaciones de la secuencia.
 * </p>
 */
public class SecuenciaException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Construye una nueva SecuenciaException con el mensaje de detalle especificado.
     *
     * @param message el mensaje de detalle.
     */
    public SecuenciaException(String message) {
        super(message);
    }

    /**
     * Construye una nueva SecuenciaException con la causa especificada.
     *
     * @param cause la causa de la excepción.
     */
    public SecuenciaException(Throwable cause) {
        super(cause);
    }

    /**
     * Construye una nueva SecuenciaException con el mensaje de detalle y la causa
     * especificados.
     *
     * @param message el mensaje de detalle.
     * @param cause   la causa de la excepción.
     */
    public SecuenciaException(String message, Throwable cause) {
        super(message, cause);
    }

}
