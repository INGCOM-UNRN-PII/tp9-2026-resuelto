package ar.unrn.agenda.modelo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests para el Patrón Composite (Grupo y Contacto)")
public class CompositeTest {

    @Test
    @DisplayName("Cálculo recursivo de cantidad total")
    void cantidadTotalRecursiva() {
        Contacto c1 = new Contacto("C1", "A", "c1@test.com",
                LocalDate.now(ZoneId.systemDefault()),
                LocalDate.now(ZoneId.systemDefault()));
        Contacto c2 = new Contacto("C2", "B", "c2@test.com",
                LocalDate.now(ZoneId.systemDefault()),
                LocalDate.now(ZoneId.systemDefault()));
        Contacto c3 = new Contacto("C3", "C", "c3@test.com",
                LocalDate.now(ZoneId.systemDefault()),
                LocalDate.now(ZoneId.systemDefault()));

        Grupo g1 = new Grupo("G1");
        g1.agregarMiembro(c1);
        g1.agregarMiembro(c2);

        Grupo g2 = new Grupo("G2");
        g2.agregarMiembro(c3);
        g2.agregarMiembro(g1); // Anidamiento

        assertEquals(1, c1.cantidadTotal());
        assertEquals(2, g1.cantidadTotal());
        assertEquals(3, g2.cantidadTotal());
    }

    @Test
    @DisplayName("Búsqueda recursiva de contactos")
    void contieneRecursivo() {
        Contacto c1 = new Contacto("C1", "A", "c1@test.com",
                LocalDate.now(ZoneId.systemDefault()),
                LocalDate.now(ZoneId.systemDefault()));
        Contacto c2 = new Contacto("C2", "B", "c2@test.com",
                LocalDate.now(ZoneId.systemDefault()),
                LocalDate.now(ZoneId.systemDefault()));

        Grupo g1 = new Grupo("G1");
        g1.agregarMiembro(c1);

        Grupo g2 = new Grupo("G2");
        g2.agregarMiembro(g1);

        assertTrue(g1.contiene(c1));
        assertTrue(g2.contiene(c1));
        assertFalse(g1.contiene(c2));
        assertFalse(g2.contiene(c2));
    }

    @Test
    @DisplayName("Gestión de miembros en Grupo")
    void gestionMiembros() {
        Grupo g = new Grupo("Test");
        Contacto c = new Contacto("C", "A", "c@test.com",
                LocalDate.now(ZoneId.systemDefault()),
                LocalDate.now(ZoneId.systemDefault()));

        g.agregarMiembro(c);
        assertEquals(1, g.cantidadTotal());

        assertTrue(g.removerMiembro(c));
        assertEquals(0, g.cantidadTotal());
        assertFalse(g.removerMiembro(c));
    }

    @Test
    @DisplayName("Obtención de nombres")
    void obtenerNombres() {
        Contacto c = new Contacto("Juan", "Perez", "j@p.com",
                LocalDate.now(ZoneId.systemDefault()),
                LocalDate.now(ZoneId.systemDefault()));
        Grupo g = new Grupo("Amigos");

        assertEquals("Juan Perez", c.obtenerNombre());
        assertEquals("Amigos", g.obtenerNombre());
    }
}
