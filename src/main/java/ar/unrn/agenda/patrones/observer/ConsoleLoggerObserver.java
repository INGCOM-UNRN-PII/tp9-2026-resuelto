package ar.unrn.agenda.patrones.observer;

import ar.unrn.agenda.modelo.Contacto;

/**
 * Observador que registra los cambios en la agenda imprimiendo mensajes por consola.
 * Implementa el patrón Observer para proveer una trazabilidad básica de operaciones.
 */
public class ConsoleLoggerObserver implements AgendaObserver {

    /**
     * Registra la adición de un nuevo contacto.
     *
     * @param contacto el contacto añadido.
     */
    @Override
    public void contactoAgregado(Contacto contacto) {
        System.out.println("[LOG] Nuevo contacto: " + contacto.obtenerNombre());
    }

    /**
     * Registra la eliminación de un contacto.
     *
     * @param contacto el contacto removido.
     */
    @Override
    public void contactoEliminado(Contacto contacto) {
        System.out.println("[LOG] Contacto eliminado: " + contacto.obtenerNombre());
    }

    /**
     * Registra el vaciado completo de la agenda.
     */
    @Override
    public void agendaLimpiada() {
        System.out.println("[LOG] Agenda vaciada completamente.");
    }
}
