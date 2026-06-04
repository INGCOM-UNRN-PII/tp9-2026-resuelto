package ar.unrn.agenda.excepciones;

import ar.unrn.excepciones.UNRNRuntimeException;

/**
 * Excepción lanzada cuando se intenta agregar un contacto que ya existe.
 */
public class ContactoDuplicadoException extends UNRNRuntimeException {

    @java.io.Serial
    private static final long serialVersionUID = 1L;

    /**
     * Construye la excepción con un mensaje detallado.
     *
     * @param mensaje el detalle del error
     */
    public ContactoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
