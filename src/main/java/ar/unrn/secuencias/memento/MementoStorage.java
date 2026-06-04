package ar.unrn.secuencias.memento;

/**
 * Define el contrato de almacenamiento para snapshots serializados.
 *
 * <p>Permite persistir y recuperar estados de manera agnóstica al medio
 * (memoria, archivos, base de datos, etc.).</p>
 */
public interface MementoStorage {

    /**
     * Guarda un snapshot serializado bajo una clave.
     *
     * @param clave identificador del snapshot.
     * @param datos estado serializado.
     */
    void guardar(String clave, BloqueSerializado datos);

    /**
     * Recupera un snapshot serializado por clave.
     *
     * @param clave identificador del snapshot.
     *
     * @return estado serializado.
     */
    BloqueSerializado recuperar(String clave);

    /**
     * Indica si existe un snapshot para la clave indicada.
     *
     * @param clave identificador del snapshot.
     *
     * @return true si existe.
     */
    boolean existe(String clave);

    /**
     * Elimina el snapshot asociado a la clave.
     *
     * @param clave identificador del snapshot.
     */
    void eliminar(String clave);
}
