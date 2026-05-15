package ar.unrn.agenda.patrones;

import ar.unrn.agenda.modelo.Contacto;
import ar.unrn.agenda.estructuras.Indexable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class AdaptadorArregloContactosTest {
    private RepositorioContactos repositorio;
    private Contacto c1;

    @BeforeEach
    void setUp() {
        this.repositorio = new AdaptadorArregloContactos();
        this.c1 = Contacto.crearAleatorio();
    }

    @Test
    void testAgregar_AumentaCantidad() {
        this.repositorio.agregar(this.c1);
        assertEquals(1, this.repositorio.cantidad());
    }

    @Test
    void testExiste_CuandoSeAgrega_RetornaVerdadero() {
        this.repositorio.agregar(this.c1);
        assertTrue(this.repositorio.existe(this.c1.obtenerEmail()));
    }
}
