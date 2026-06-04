package ar.unrn.agenda.modelo;

import ar.unrn.agenda.excepciones.ContactoDuplicadoException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests para Agenda")
public class AgendaTest {

    private Agenda agenda;
    private Contacto juan;
    private Contacto ana;

    @BeforeEach
    void setUp() {
        agenda = new Agenda();
        juan = new Contacto("Juan", "Perez", "juan@test.com", LocalDate.of(1990, 1, 1)
                , LocalDate.now(ZoneId.systemDefault()));
        ana = new Contacto("Ana", "Gomez", "ana@test.com", LocalDate.of(1992, 5, 5),
                LocalDate.now(ZoneId.systemDefault()));
    }

    @Test
    @DisplayName("Agregar contactos y verificar cantidad")
    void agregarContactos() {
        agenda.agregarContacto(juan);
        agenda.agregarContacto(ana);
        assertEquals(2, agenda.cantidadTotalDeContactos());
    }

    @Test
    @DisplayName("No permitir contactos con el mismo email")
    void agregarDuplicado() {
        agenda.agregarContacto(juan);
        Contacto juan2 = new Contacto("Otro", "Juan", "juan@test.com",
                LocalDate.now(ZoneId.systemDefault()),
                LocalDate.now(ZoneId.systemDefault()));
        assertThrows(ContactoDuplicadoException.class,
                () -> agenda.agregarContacto(juan2));
    }

    @Test
    @DisplayName("Eliminar contacto por email")
    void eliminarContacto() {
        agenda.agregarContacto(juan);
        assertTrue(agenda.eliminarContacto("juan@test.com"));
        assertEquals(0, agenda.cantidadTotalDeContactos());
        assertFalse(agenda.eliminarContacto("juan@test.com"));
    }

    @Test
    @DisplayName("Buscar contacto por email")
    void buscarContacto() {
        agenda.agregarContacto(juan);
        Contacto encontrado = agenda.buscarContactoPorEmail("juan@test.com");
        assertNotNull(encontrado);
        assertEquals(juan, encontrado);
    }

    @Test
    @DisplayName("Listar contactos ordenados por nombre y apellido")
    void listarOrdenadosNombre() {
        agenda.agregarContacto(juan); // Juan Perez
        agenda.agregarContacto(ana);  // Ana Gomez

        Iterator<Contacto> it =
                agenda.listarContactosOrdenadosPorNombreApellido().iterator();
        assertEquals(ana, it.next());
        assertEquals(juan, it.next());
    }

    @Test
    @DisplayName("Listar contactos ordenados por apellido y nombre")
    void listarOrdenadosApellido() {
        agenda.agregarContacto(juan); // Perez Juan
        agenda.agregarContacto(ana);  // Gomez Ana

        Iterator<Contacto> it =
                agenda.listarContactosOrdenadosPorApellidoNombre().iterator();
        assertEquals(ana, it.next());
        assertEquals(juan, it.next());
    }

    @Test
    @DisplayName("Listar contactos ordenados por fecha de nacimiento")
    void listarOrdenadosFecha() {
        agenda.agregarContacto(juan); // 1990
        agenda.agregarContacto(ana);  // 1992

        Iterator<Contacto> it =
                agenda.listarContactosOrdenadosPorFechaDeNacimiento().iterator();
        assertEquals(juan, it.next());
        assertEquals(ana, it.next());
    }

    @Test
    @DisplayName("Limpiar agenda")
    void limpiarAgenda() {
        agenda.agregarContacto(juan);
        agenda.agregarContacto(ana);
        agenda.limpiarAgenda();
        assertEquals(0, agenda.cantidadTotalDeContactos());
    }
}
