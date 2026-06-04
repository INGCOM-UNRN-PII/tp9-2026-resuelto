package ar.unrn.agenda.excepciones;

import ar.unrn.excepciones.UNRNRuntimeException;

/**
 * Excepción lanzada cuando no se encuentra un contacto.
 */
public class ContactoNoEncontradoException extends UNRNRuntimeException {

    @java.io.Serial
    private static final long serialVersionUID = 1L;

    /**
     * Construye la excepción con un mensaje detallado.
     *
     * @param mensaje el detalle del error
     */
    public ContactoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
