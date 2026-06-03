package ar.unrn.agenda.patrones.command;

import ar.unrn.agenda.modelo.Agenda;
import ar.unrn.agenda.modelo.Contacto;

/**
 * Comando para agregar un contacto a la agenda.
 * Implementa el patrón Command soportando la operación de deshacer.
 */
public class AgregarContactoCommand implements AgendaCommand {

    /**
     * La agenda sobre la cual opera el comando.
     */
    private final Agenda agenda;

    /**
     * El contacto que será gestionado por este comando.
     */
    private final Contacto contacto;

    /**
     * Crea un nuevo comando para insertar un contacto.
     *
     * @param agenda   la agenda de destino.
     * @param contacto el contacto a añadir.
     */
    public AgregarContactoCommand(Agenda agenda, Contacto contacto) {
        this.agenda = agenda;
        this.contacto = contacto;
    }

    /**
     * Inserta el contacto en la agenda.
     */
    @Override
    public void ejecutar() {
        this.agenda.agregarContacto(contacto);
    }

    /**
     * Remueve el contacto previamente insertado utilizando su email.
     */
    @Override
    public void deshacer() {
        this.agenda.eliminarContacto(contacto.formatear("{email}"));
    }
}
