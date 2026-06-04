package ar.unrn.agenda.excepciones;

import ar.unrn.excepciones.UNRNRuntimeException;

/**
 * Excepción lanzada cuando un dato provisto no es válido.
 */
public class DatoInvalidoException extends UNRNRuntimeException {

    @java.io.Serial
    private static final long serialVersionUID = 1L;

    /**
     * Construye la excepción con un mensaje detallado.
     *
     * @param mensaje el detalle del error
     */
    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
