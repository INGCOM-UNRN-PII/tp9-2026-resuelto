package ar.unrn.agenda.patrones.command;

/**
 * Interfaz base para el patrón Command (Nivel B). Encapsula una acción sobre la agenda,
 * permitiendo su ejecución diferida y reversión.
 */
public interface AgendaCommand {

    /**
     * Ejecuta la operación encapsulada en este objeto.
     *
     * @contract.post El estado de la agenda asociada debe reflejar el cambio.
     */
    void ejecutar();

    /**
     * Revierte los efectos de la última ejecución de este comando.
     *
     * @contract.post La agenda debe retornar al estado exacto previo a la última llamada
     * a {@code ejecutar()}.
     */
    void deshacer();
}
