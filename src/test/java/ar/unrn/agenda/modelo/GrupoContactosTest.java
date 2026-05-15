package ar.unrn.agenda.modelo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class GrupoContactosTest {
    private Contacto c1;
    private Contacto c2;
    private Contacto c3;
    private GrupoContactos raiz;
    private GrupoContactos rama;

    @BeforeEach
    void setUp() {
        this.c1 = new Contacto("Profesor", "X", "prof@test.com", LocalDate.of(1980, 1, 1), LocalDate.now());
        this.c2 = new Contacto("Alumno", "A", "a@test.com", LocalDate.of(2000, 1, 1), LocalDate.now());
        this.c3 = new Contacto("Alumno", "B", "b@test.com", LocalDate.of(2001, 1, 1), LocalDate.now());
        
        this.raiz = new GrupoContactos("Facultad");
        this.rama = new GrupoContactos("Compañeros");
        
        this.rama.agregarComponente(this.c2);
        this.rama.agregarComponente(this.c3);
        
        this.raiz.agregarComponente(this.rama);
        this.raiz.agregarComponente(this.c1);
    }

    @Test
    void testCantidadTotal_SumaContactosEnSubgrupos() {
        assertEquals(3, this.raiz.cantidadTotal());
        assertEquals(2, this.rama.cantidadTotal());
    }

    @Test
    void testContiene_BuscaRecursivamente() {
        assertTrue(this.raiz.contiene(this.c2));
        assertTrue(this.raiz.contiene(this.c1));
        
        Contacto extranio = new Contacto("Nadie", "N", "n@test.com", LocalDate.of(1990, 1, 1), LocalDate.now());
        assertFalse(this.raiz.contiene(extranio));
    }
}
