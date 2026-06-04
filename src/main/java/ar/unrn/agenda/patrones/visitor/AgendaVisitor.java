package ar.unrn.agenda.patrones.visitor;

import ar.unrn.agenda.modelo.Agenda;
import ar.unrn.agenda.modelo.Contacto;

/**
 * Interfaz para el patrón Visitor (Nivel B).
 * Permite realizar operaciones sobre la estructura de la agenda (reportes, exportación)
 * sin modificar las clases del modelo de dominio.
 */
public interface AgendaVisitor {

    /**
     * Define la operación a realizar cuando se visita un contacto individual.
     *
     * @param contacto que está siendo visitado.
     *
     * @contract.pre {@code contacto != null}
     */
    void visitarContacto(Contacto contacto);

    /**
     * Define la operación a realizar cuando se visita la agenda como un todo.
     *
     * @param agenda que está siendo visitada.
     *
     * @contract.pre {@code agenda != null}
     */
    void visitarAgenda(Agenda agenda);
}
