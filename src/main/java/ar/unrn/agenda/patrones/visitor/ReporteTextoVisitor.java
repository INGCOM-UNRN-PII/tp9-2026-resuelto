package ar.unrn.agenda.patrones.visitor;

import ar.unrn.agenda.modelo.Agenda;
import ar.unrn.agenda.modelo.Contacto;

/**
 * Genera un reporte textual estructurado de la agenda y sus contactos. Implementa el
 * patrón Visitor para extraer información de la estructura del modelo.
 */
public class ReporteTextoVisitor implements AgendaVisitor {

    /**
     * Acumulador de la cadena de texto del reporte.
     */
    private final StringBuilder reporte = new StringBuilder();

    /**
     * Añade la información de un contacto al reporte actual.
     *
     * @param contacto el contacto visitado.
     */
    @Override
    public void visitarContacto(Contacto contacto) {
        reporte.append(" - ").append(contacto.toString()).append("\n");
    }

    /**
     * Añade el encabezado de la agenda al reporte actual.
     *
     * @param agenda la agenda visitada.
     */
    @Override
    public void visitarAgenda(Agenda agenda) {
        reporte.append("REPORTE DE AGENDA (Total: ")
                .append(agenda.cantidadTotalDeContactos())
                .append(")\n");
    }

    /**
     * Retorna el contenido completo del reporte generado hasta el momento.
     *
     * @return cadena con el reporte formateado.
     */
    public String obtenerReporte() {
        return reporte.toString();
    }
}
