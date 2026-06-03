package ar.unrn.secuencias.excepciones;

/**
 * Lanzada cuando se detectan inconsistencias o errores en la configuración
 * de una secuencia, típicamente durante el proceso de construcción (Builder).
 */
public class ConfiguracionInvalidaException extends SecuenciaException {

    private static final long serialVersionUID = 1L;

    /**
     * Construye una nueva ConfiguracionInvalidaException con el mensaje especificado.
     *
     * @param message el mensaje de detalle.
     */
    public ConfiguracionInvalidaException(String message) {
        super(message);
    }
}
