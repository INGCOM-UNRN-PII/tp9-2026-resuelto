package ar.unrn.agenda.patrones.factory;

import ar.unrn.agenda.modelo.Agenda;
import ar.unrn.agenda.modelo.Contacto;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class AgendaFactoryCoverageTest {

    @Test
    void cubrirRapidaAgendaFactory() {
        AgendaFactory factory = new AgendaFactory.RapidaAgendaFactory();
        Agenda agenda = factory.crearAgenda();
        assertNotNull(agenda);

        Contacto c = new Contacto("Rapido", "Factory", "rapida@factory.com",
                LocalDate.of(1990, 1, 1), LocalDate.of(2024, 1, 1));
        agenda.agregarContacto(c);
        assertEquals(1, agenda.cantidadTotalDeContactos());
    }
}
