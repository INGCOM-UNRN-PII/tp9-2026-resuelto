package ar.unrn.agenda.modelo;

import ar.unrn.agenda.excepciones.DatoInvalidoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests para Contacto")
public class ContactoTest {

    @Test
    @DisplayName("Crear contacto válido")
    void crearContactoValido() {
        LocalDate nac = LocalDate.of(1990, 1, 1);
        LocalDate ult = LocalDate.now(ZoneId.systemDefault());
        Contacto contacto = new Contacto("Juan", "Perez", "juan@test.com", nac, ult);

        assertEquals("Juan", contacto.formatear("{nombre}"));
        assertEquals("Perez", contacto.formatear("{apellido}"));
        assertEquals("juan@test.com", contacto.formatear("{email}"));
        assertTrue(contacto.formatear("{nacimiento}").contains("01/01/1990"));
    }

    @Test
    @DisplayName("Lanzar excepción con datos inválidos")
    void crearContactoInvalido() {
        LocalDate hoy = LocalDate.now(ZoneId.systemDefault());
        assertThrows(DatoInvalidoException.class, () -> new Contacto("", "Perez", "j@t" +
                ".com", hoy, hoy));
        assertThrows(DatoInvalidoException.class, () -> new Contacto("Juan", null, "j" +
                "@t.com", hoy, hoy));
        assertThrows(DatoInvalidoException.class, () -> new Contacto("Juan", "Perez",
                "email_sin_arroba", hoy, hoy));
        assertThrows(DatoInvalidoException.class, () -> new Contacto("Juan", "Perez",
                "j@t.com", null, hoy));
        assertThrows(DatoInvalidoException.class, () -> new Contacto("Juan", "Perez",
                "j@t.com", hoy, null));
    }

    @Test
    @DisplayName("Igualdad basada en email")
    void igualdadContactos() {
        LocalDate hoy = LocalDate.now(ZoneId.systemDefault());
        Contacto c1 = new Contacto("Juan", "Perez", "juan@test.com", hoy, hoy);
        Contacto c2 = new Contacto("Otro", "Mas", "juan@test.com", hoy, hoy);
        Contacto c3 = new Contacto("Juan", "Perez", "otro@test.com", hoy, hoy);

        assertEquals(c1, c2);
        assertNotEquals(c1, c3);
    }

    @Test
    @DisplayName("Filtros de contacto adicionales")
    void filtrosContactoExtra() {
        LocalDate nac = LocalDate.of(1990, 1, 1);
        LocalDate ult = LocalDate.now(ZoneId.systemDefault());
        Contacto c = new Contacto("Juan", "Perez", "juan@test.com", nac, ult);

        assertTrue(Contacto.nuevoFiltro().apellidoContiene("Per").build().cumple(c));
        assertFalse(Contacto.nuevoFiltro().apellidoContiene("ZZZ").build().cumple(c));
        assertTrue(Contacto.nuevoFiltro().nombreContiene("ju").build().cumple(c));
        assertFalse(Contacto.nuevoFiltro().nombreContiene("zzz").build().cumple(c));
        assertTrue(Contacto.nuevoFiltro().nacidoEn(nac).build().cumple(c));
        assertFalse(Contacto.nuevoFiltro().nacidoEn(nac.plusDays(1)).build().cumple(c));
        assertTrue(Contacto.nuevoFiltro().ultimoContactoEn(ult).build().cumple(c));
        assertFalse(Contacto.nuevoFiltro().ultimoContactoEn(ult.minusDays(1)).build().cumple(c));
        assertFalse(Contacto.nuevoFiltro().emailIgual("otro@test.com").build().cumple(c));
    }

    @Test
    @DisplayName("Comparadores de contacto")
    void comparadoresContacto() {
        Contacto c1 = new Contacto("A", "Z", "a@t.com", LocalDate.of(1990, 1, 1),
                LocalDate.of(2023, 1, 1));
        Contacto c2 = new Contacto("B", "Y", "b@t.com", LocalDate.of(1991, 1, 1),
                LocalDate.of(2022, 1, 1));

        assertTrue(Contacto.ordenPorEmail().compare(c1, c2) < 0);
        assertTrue(Contacto.ordenPorNombre().compare(c1, c2) < 0);
        assertTrue(Contacto.ordenPorApellido().compare(c1, c2) > 0);
        assertTrue(Contacto.ordenPorFechaNacimiento().compare(c1, c2) < 0);
        assertTrue(Contacto.ordenPorFechaUltimoContacto().compare(c1, c2) > 0);
    }
}
