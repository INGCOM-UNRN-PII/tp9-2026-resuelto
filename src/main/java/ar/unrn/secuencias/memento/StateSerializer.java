package ar.unrn.secuencias.memento;

/**
 * Contrato para serializar y deserializar estados.
 *
 * @param <T> tipo de estado a persistir.
 */
public interface StateSerializer<T extends EstadoMemento> {

    /**
     * Convierte el estado a bytes.
     *
     * @param estado estado a serializar.
     *
     * @return bloque serializado.
     */
    BloqueSerializado serializar(T estado);

    /**
     * Reconstruye el estado desde bytes.
     *
     * @param datos bloque serializado.
     *
     * @return estado reconstruido.
     */
    T deserializar(BloqueSerializado datos);
}
