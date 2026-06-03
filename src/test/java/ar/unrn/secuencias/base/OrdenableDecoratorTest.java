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
        ArregloDinamico<Integer> motor = new ArregloDinamico<>();
        motor.agregar(30);
        motor.agregar(10);
        motor.agregar(20);

        OrdenableDecorator<Integer> arreglo = new OrdenableDecorator<>(motor);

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
        ArregloDinamico<Integer> motor = new ArregloDinamico<>();
        motor.agregar(10);
        motor.agregar(30);
        motor.agregar(20);

        OrdenableDecorator<Integer> arreglo = new OrdenableDecorator<>(motor);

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
        ArregloDinamico<Integer> motor = new ArregloDinamico<>();
        motor.agregar(10);
        motor.agregar(20);
        motor.agregar(10);

        OrdenableDecorator<Integer> arreglo = new OrdenableDecorator<>(motor);

        Iterator<Integer> it = arreglo.ordenadoPor(Comparator.naturalOrder()).iterator();

        assertEquals(10, it.next());
        assertEquals(10, it.next());
        assertEquals(20, it.next());
        assertFalse(it.hasNext());
    }
}
