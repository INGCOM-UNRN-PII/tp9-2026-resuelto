package ar.unrn.secuencias.excepciones;

/**
 * Excepción lanzada cuando se intenta acceder a un índice que está fuera de los límites
 * permitidos de la secuencia.
 * <p>
 * Para evitar esta excepción, asegúrese de que el índice se encuentre entre 0 y el
 * tamaño de la secuencia menos uno.
 * </p>
 */
public class IndiceFueraDeRangoException extends SecuenciaException {

    private static final long serialVersionUID = 1L;

    /**
     * Construye una nueva IndiceFueraDeRangoException con el mensaje de detalle
     * especificado.
     *
     * @param mensaje el mensaje de detalle.
     */
    public IndiceFueraDeRangoException(String mensaje) {
        super(mensaje);
    }

    /**
     * Construye una nueva IndiceFueraDeRangoException detallando el índice erróneo y el
     * largo total.
     *
     * @param indice el índice que causó la excepción.
     * @param largo  el largo actual de la secuencia.
     */
    public IndiceFueraDeRangoException(int indice, int largo) {
        super(String.format("Índice %d fuera de rango para largo %d", indice, largo));
    }

    /**
     * Construye una nueva IndiceFueraDeRangoException con la causa especificada.
     *
     * @param cause la causa de la excepción.
     */
    public IndiceFueraDeRangoException(Throwable cause) {
        super(cause);
    }

    /**
     * Construye una nueva IndiceFueraDeRangoException con el mensaje de detalle y la
     * causa especificados.
     *
     * @param mensaje el mensaje de detalle.
     * @param cause   la causa de la excepción.
     */
    public IndiceFueraDeRangoException(String mensaje, Throwable cause) {
        super(mensaje, cause);
    }
}
