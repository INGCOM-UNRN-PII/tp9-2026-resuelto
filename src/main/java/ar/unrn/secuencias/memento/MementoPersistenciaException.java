package ar.unrn.secuencias.memento;

/**
 * Excepción de infraestructura para fallos de persistencia del patrón memento.
 */
public class MementoPersistenciaException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Crea la excepción con mensaje.
     *
     * @param mensaje detalle del error.
     */
    public MementoPersistenciaException(String mensaje) {
        super(mensaje);
    }

    /**
     * Crea la excepción con mensaje y causa.
     *
     * @param mensaje detalle del error.
     * @param causa   error original.
     */
    public MementoPersistenciaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
