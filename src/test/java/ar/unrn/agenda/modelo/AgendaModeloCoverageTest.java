package ar.unrn.agenda.modelo;

import ar.unrn.agenda.patrones.observer.AgendaObserver;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests de Cobertura para Agenda Modelo")
public class AgendaModeloCoverageTest {

    @Test
    @DisplayName("Edge cases en Agenda")
    void testAgendaEdgeCases() {
        Agenda agenda = new Agenda();
        // Agenda no lanza NPE al agregar null, simplemente lo ignora según el código
        agenda.agregarObservador(null);
        
        agenda.agregarObservador(new AgendaObserver() {
            @Override public void contactoAgregado(Contacto c) {}
            @Override public void contactoEliminado(Contacto c) {}
            @Override public void agendaLimpiada() {}
        });

        assertThrows(NullPointerException.class, 
                () -> agenda.buscarContactoPorEmail(null));
    }

    @Test
    @DisplayName("Cobertura de Grupo y Composite")
    void testGrupoCompositeCoverage() {
        Grupo grupo = new Grupo("Test");
        assertEquals("Test", grupo.obtenerNombre());
        
        Contacto c1 = new Contacto("J", "P", "j@p.com", LocalDate.now(ZoneId.systemDefault()));
        grupo.agregarMiembro(c1);
        
        assertTrue(grupo.contiene(c1));
        assertEquals(1, grupo.cantidadTotal());
        
        Contacto c2 = new Contacto("O", "M", "o@m.com", LocalDate.now(ZoneId.systemDefault()));
        assertFalse(grupo.contiene(c2));
        
        assertThrows(IllegalArgumentException.class, () -> grupo.agregarMiembro(null));
        // Nota: Grupo no impide duplicados en agregarMiembro, por eso no lanza excepción
        grupo.agregarMiembro(c1);
        assertEquals(2, grupo.cantidadTotal());
    }

    @Test
    @DisplayName("Cobertura de Filtradores unificados en Builder")
    void testUnifiedFiltersCoverage() {
        Contacto c1 = new Contacto("Juan", "Perez", "juan@p.com", 
                LocalDate.of(1990, 1, 1), LocalDate.of(2024, 1, 1));
        
        // Verificamos que los mismos criterios sigan funcionando vía Builder
        assertFalse(Contacto.nuevoFiltro().emailIgual("zzz@x.com").build().cumple(c1));
        assertTrue(Contacto.nuevoFiltro().apellidoContiene("per").build().cumple(c1));
        assertTrue(Contacto.nuevoFiltro().nacidoEn(LocalDate.of(1990, 1, 1)).build().cumple(c1));
        assertTrue(Contacto.nuevoFiltro().ultimoContactoEn(LocalDate.of(2024, 1, 1)).build().cumple(c1));
        assertTrue(Contacto.nuevoFiltro().nombreContiene("Ju").build().cumple(c1));
        assertTrue(Contacto.nuevoFiltro().nacidoAntesDe(LocalDate.of(1991, 1, 1)).build().cumple(c1));
        assertTrue(Contacto.nuevoFiltro().nacidoDespuesDe(LocalDate.of(1989, 1, 1)).build().cumple(c1));
    }
}
