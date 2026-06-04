package ar.unrn.agenda.patrones.observer;

import ar.unrn.agenda.modelo.Contacto;

/**
 * Interfaz para los observadores de cambios en la Agenda.
 * Implementa el patrón Observer (Nivel B).
 *
 * <p>Define el contrato para objetos que desean ser notificados ante mutaciones
 * en el estado de la agenda raíz.</p>
 */
public interface AgendaObserver {

    /**
     * Notificado inmediatamente después de agregar exitosamente un contacto.
     *
     * @param contacto el contacto que fue añadido a la agenda.
     *
     * @contract.pre {@code contacto != null}
     */
    void contactoAgregado(Contacto contacto);

    /**
     * Notificado inmediatamente después de remover exitosamente un contacto.
     *
     * @param contacto el contacto que fue eliminado de la agenda.
     *
     * @contract.pre {@code contacto != null}
     */
    void contactoEliminado(Contacto contacto);

    /**
     * Notificado después de vaciar completamente la colección de la agenda.
     */
    void agendaLimpiada();
}
