package ar.unrn.agenda.modelo;

import ar.unrn.agenda.estructuras.Indexable;
import ar.unrn.agenda.excepciones.ContactoDuplicadoException;
import ar.unrn.agenda.excepciones.ContactoNoEncontradoException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class AgendaTest {
    private Agenda agenda;
    private Contacto c1;
    private Contacto c2;

    @BeforeEach
    void setUp() {
        this.agenda = new Agenda();
        this.c1 = new Contacto("A", "B", "a@test.com", LocalDate.of(2000, 1, 1), LocalDate.now());
        this.c2 = new Contacto("C", "D", "c@test.com", LocalDate.of(1990, 1, 1), LocalDate.now());
    }

    @Test
    void testAgregarContacto_CuandoEsNuevo_AumentaCantidad() {
        this.agenda.agregarContacto(this.c1);
        assertEquals(1, this.agenda.cantidadTotalDeContactos());
    }

    @Test
    void testAgregarContacto_CuandoYaExiste_LanzaContactoDuplicadoException() {
        this.agenda.agregarContacto(this.c1);
        assertThrows(ContactoDuplicadoException.class, () -> {
            this.agenda.agregarContacto(this.c1);
        });
    }

    @Test
    void testEliminarContacto_CuandoExiste_DisminuyeCantidad() {
        this.agenda.agregarContacto(this.c1);
        boolean eliminado = this.agenda.eliminarContacto("a@test.com");
        assertTrue(eliminado);
        assertEquals(0, this.agenda.cantidadTotalDeContactos());
    }

    @Test
    void testBuscarContactoPorEmail_CuandoExiste_RetornaContacto() {
        this.agenda.agregarContacto(this.c1);
        Contacto encontrado = this.agenda.buscarContactoPorEmail("a@test.com");
        assertEquals(this.c1, encontrado);
    }

    @Test
    void testBuscarContactoPorEmail_CuandoNoExiste_LanzaContactoNoEncontradoException() {
        assertThrows(ContactoNoEncontradoException.class, () -> {
            this.agenda.buscarContactoPorEmail("no@existe.com");
        });
    }
}
