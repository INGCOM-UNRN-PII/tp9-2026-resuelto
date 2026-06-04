package ar.unrn.agenda.modelo;

import ar.unrn.agenda.patrones.observer.AgendaObserver;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class AgendaModeloCoverageTest {

    @Test
    void cubrirRamasPendientesAgendaYGrupoYContacto() {
        Agenda agenda = new Agenda();
        agenda.agregarObservador(null);

        Contacto c1 = new Contacto("Ana", "Perez", "ana@x.com", LocalDate.of(1990, 1,
                1), LocalDate.of(2024, 1, 1));
        Contacto c2 = new Contacto("Beto", "Lopez", "beto@x.com", LocalDate.of(1991, 2
                , 2), LocalDate.of(2024, 2, 2));
        agenda.agregarContacto(c1);

        assertNull(agenda.buscarContactoPorEmail("no@existe.com"));
        assertThrows(NullPointerException.class,
                () -> agenda.buscarContactoPorEmail(null));
        assertFalse(agenda.eliminarContacto("no@existe.com"));

        final boolean[] eliminado = {false};
        final boolean[] limpiada = {false};
        agenda.agregarObservador(new AgendaObserver() {
            @Override
            public void contactoAgregado(Contacto contacto) {
            }

            @Override
            public void contactoEliminado(Contacto contacto) {
                eliminado[0] = true;
            }

            @Override
            public void agendaLimpiada() {
                limpiada[0] = true;
            }
        });

        assertTrue(agenda.eliminarContacto(c1.formatear("{email}")));
        assertTrue(eliminado[0]);
        agenda.agregarContacto(c2);
        agenda.limpiarAgenda();
        assertTrue(limpiada[0]);

        Grupo grupo = new Grupo("Equipo");
        assertThrows(IllegalArgumentException.class, () -> new Grupo(""));
        assertThrows(IllegalArgumentException.class, () -> grupo.agregarMiembro(null));
        assertFalse(grupo.removerMiembro(c1));
        grupo.agregarMiembro(c1);
        assertTrue(grupo.removerMiembro(c1));

        assertFalse(c1.equals("otro"));
        assertEquals("Ana Perez", c1.obtenerNombre());
        assertFalse(Contacto.filtroPorEmail("zzz@x.com").cumple(c1));
        assertTrue(c1.filtroPorApellido("per").cumple(c1));
        assertTrue(c1.filtroPorFechaNacimiento(LocalDate.of(1990, 1, 1)).cumple(c1));
        assertTrue(c1.filtroPorFechaUltimoContacto(LocalDate.of(2024, 1, 1)).cumple(c1));
        assertNotNull(Contacto.crearAleatorio());
    }
}
