package ar.unrn.agenda.patrones;

import ar.unrn.agenda.modelo.Contacto;
import ar.unrn.agenda.estructuras.ListaIndexable;
import ar.unrn.agenda.estructuras.Indexable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrdenadorTest {
    private ListaIndexable<Contacto> lista;
    private Contacto c1;
    private Contacto c2;
    private Contacto c3;

    @BeforeEach
    void setUp() {
        this.lista = new ListaIndexable<>();
        this.c1 = new Contacto("Z", "A", "z@test.com", LocalDate.of(1990, 1, 1), LocalDate.now());
        this.c2 = new Contacto("A", "C", "a@test.com", LocalDate.of(2000, 1, 1), LocalDate.now());
        this.c3 = new Contacto("A", "B", "b@test.com", LocalDate.of(1980, 1, 1), LocalDate.now());
        this.lista.agregar(this.c1);
        this.lista.agregar(this.c2);
        this.lista.agregar(this.c3);
    }

    @Test
    void testOrdenarPorNombreApellido_RetornaOrdenCorrecto() {
        Ordenador ordenador = new OrdenadorPorNombreApellido();
        Indexable<Contacto> ordenada = ordenador.ordenar(this.lista);
        assertEquals(this.c3, ordenada.obtener(0));
        assertEquals(this.c2, ordenada.obtener(1));
        assertEquals(this.c1, ordenada.obtener(2));
    }

    @Test
    void testOrdenarPorApellidoNombre_RetornaOrdenCorrecto() {
        Ordenador ordenador = new OrdenadorPorApellidoNombre();
        Indexable<Contacto> ordenada = ordenador.ordenar(this.lista);
        assertEquals(this.c1, ordenada.obtener(0)); // A
        assertEquals(this.c3, ordenada.obtener(1)); // B
        assertEquals(this.c2, ordenada.obtener(2)); // C
    }

    @Test
    void testOrdenarPorFechaNacimiento_RetornaOrdenCorrecto() {
        Ordenador ordenador = new OrdenadorPorFechaNacimiento();
        Indexable<Contacto> ordenada = ordenador.ordenar(this.lista);
        assertEquals(this.c3, ordenada.obtener(0)); // 1980
        assertEquals(this.c1, ordenada.obtener(1)); // 1990
        assertEquals(this.c2, ordenada.obtener(2)); // 2000
    }
}
