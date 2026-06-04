package ar.unrn.secuencias.memento;

/**
 * Contrato para serializar y deserializar estados.
 *
 * @param <T> tipo de estado a persistir.
 */
public interface StateSerializer<T> {

    /**
     * Convierte el estado a bytes.
     *
     * @param estado estado a serializar.
     *
     * @return arreglo de bytes serializado.
     */
    byte[] serializar(T estado);

    /**
     * Reconstruye el estado desde bytes.
     *
     * @param datos bytes serializados.
     *
     * @return estado reconstruido.
     */
    T deserializar(byte[] datos);
}
