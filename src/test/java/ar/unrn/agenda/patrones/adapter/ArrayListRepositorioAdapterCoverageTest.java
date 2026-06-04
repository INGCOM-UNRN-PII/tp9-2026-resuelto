package ar.unrn.agenda.patrones.adapter;

import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class ArrayListRepositorioAdapterCoverageTest {

    @Test
    void cubrirOperacionesDelAdapter() {
        ArrayListRepositorioAdapter<Integer> adapter =
                new ArrayListRepositorioAdapter<>();
        adapter.agregar(3);
        adapter.agregar(1);
        adapter.agregar(2);

        assertEquals(3, adapter.largo());
        assertTrue(adapter.contiene(1));
        assertFalse(adapter.contiene(99));
        assertTrue(adapter.contiene(n -> n % 2 == 0));
        assertFalse(adapter.contiene(n -> n > 10));
        assertEquals(0, adapter.indiceDe(3));
        assertEquals(-1, adapter.indiceDe(99));
        assertEquals(2, adapter.ultimoIndiceDe(2));
        assertEquals(-1, adapter.ultimoIndiceDe(100));
        assertEquals(1, adapter.indiceDe(n -> n == 1));
        assertEquals(-1, adapter.indiceDe(n -> n == 99));
        assertEquals(2, adapter.ultimoIndiceDe(n -> n < 3));
        assertEquals(-1, adapter.ultimoIndiceDe(n -> n < 0));
        assertEquals(2, adapter.cuantosCoinciden(n -> n <= 2));

        adapter.modificar(0, 5);
        assertEquals(5, adapter.obtener(0));
        assertEquals(5, adapter.remover(0));

        Iterator<Integer> it = adapter.iterator();
        assertTrue(it.hasNext());
        assertNotNull(it.next());
    }

    @Test
    void cubrirCoincidenciasYOrdenado() {
        ArrayListRepositorioAdapter<Integer> adapter =
                new ArrayListRepositorioAdapter<>();
        adapter.agregar(4);
        adapter.agregar(2);
        adapter.agregar(3);

        Iterator<Integer> coincidencias =
                adapter.coincidencias(n -> n % 2 == 0).iterator();
        assertTrue(coincidencias.hasNext());
        assertEquals(4, coincidencias.next());
        assertTrue(coincidencias.hasNext());
        assertEquals(2, coincidencias.next());
        assertFalse(coincidencias.hasNext());
        assertThrows(NoSuchElementException.class, coincidencias::next);

        Iterator<Integer> ordenado =
                adapter.ordenadoPor(Comparator.naturalOrder()).iterator();
        assertEquals(2, ordenado.next());
        assertEquals(3, ordenado.next());
        assertEquals(4, ordenado.next());
    }
}
