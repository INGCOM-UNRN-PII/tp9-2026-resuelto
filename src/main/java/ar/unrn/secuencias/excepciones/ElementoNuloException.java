package ar.unrn.secuencias.excepciones;

/**
 * Excepción lanzada cuando se intenta utilizar un elemento nulo en una secuencia que no
 * los permite.
 * <p>
 * Para evitar esta excepción, verifique que el elemento no sea {@code null} antes de
 * operarlo.
 * </p>
 */
public class ElementoNuloException extends ElementoInvalidoException {

    private static final long serialVersionUID = 1L;

    /**
     * Construye una nueva ElementoNuloException con un mensaje por defecto.
     */
    public ElementoNuloException() {
        super("El elemento no puede ser nulo para esta secuencia.");
    }

    /**
     * Construye una nueva ElementoNuloException con el mensaje de detalle especificado.
     *
     * @param mensaje el mensaje de detalle.
     */
    public ElementoNuloException(String mensaje) {
        super(mensaje);
    }

    /**
     * Construye una nueva ElementoNuloException con la causa especificada.
     *
     * @param cause la causa de la excepción.
     */
    public ElementoNuloException(Throwable cause) {
        super(cause);
    }

    /**
     * Construye una nueva ElementoNuloException con el mensaje de detalle y la causa
     * especificados.
     *
     * @param mensaje el mensaje de detalle.
     * @param cause   la causa de la excepción.
     */
    public ElementoNuloException(String mensaje, Throwable cause) {
        super(mensaje, cause);
    }
}
