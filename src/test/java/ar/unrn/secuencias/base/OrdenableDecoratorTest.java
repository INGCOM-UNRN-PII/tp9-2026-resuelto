package ar.unrn.secuencias.base;

import ar.unrn.secuencias.base.decorator.OrdenableDecorator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests para ArregloOrdenable")
public class OrdenableDecoratorTest {

    @Test
    @DisplayName("Iterar elementos en orden ascendente")
    void iterarOrdenAscendente() {
        OrdenableDecorator<Integer> arreglo = new OrdenableDecorator<>();
        arreglo.agregar(30);
        arreglo.agregar(10);
        arreglo.agregar(20);

        Iterable<Integer> ordenado = arreglo.ordenadoPor(Comparator.naturalOrder());
        Iterator<Integer> it = ordenado.iterator();

        assertTrue(it.hasNext());
        assertEquals(10, it.next());
        assertTrue(it.hasNext());
        assertEquals(20, it.next());
        assertTrue(it.hasNext());
        assertEquals(30, it.next());
        assertFalse(it.hasNext());
    }

    @Test
    @DisplayName("Iterar elementos en orden descendente")
    void iterarOrdenDescendente() {
        OrdenableDecorator<Integer> arreglo = new OrdenableDecorator<>();
        arreglo.agregar(10);
        arreglo.agregar(30);
        arreglo.agregar(20);

        Iterable<Integer> ordenado = arreglo.ordenadoPor(Comparator.reverseOrder());
        Iterator<Integer> it = ordenado.iterator();

        assertTrue(it.hasNext());
        assertEquals(30, it.next());
        assertTrue(it.hasNext());
        assertEquals(20, it.next());
        assertTrue(it.hasNext());
        assertEquals(10, it.next());
        assertFalse(it.hasNext());
    }

    @Test
    @DisplayName("Ordenamiento con elementos duplicados")
    void ordenarDuplicados() {
        OrdenableDecorator<Integer> arreglo = new OrdenableDecorator<>();
        arreglo.agregar(10);
        arreglo.agregar(20);
        arreglo.agregar(10);

        Iterator<Integer> it = arreglo.ordenadoPor(Comparator.naturalOrder()).iterator();

        assertEquals(10, it.next());
        assertEquals(10, it.next());
        assertEquals(20, it.next());
        assertFalse(it.hasNext());
    }
}
