package ar.unrn.secuencias.base;

import ar.unrn.secuencias.base.decorator.FiltrableDecorador;
import ar.unrn.secuencias.interfaces.Filtrator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests para ArregloFiltrable")
public class FiltrableDecoradorTest {

    @Test
    @DisplayName("Filtrar elementos que cumplen una condición")
    void filtrarElementos() {
        FiltrableDecorador<Integer> arreglo = new FiltrableDecorador<>();
        arreglo.agregar(1);
        arreglo.agregar(2);
        arreglo.agregar(3);
        arreglo.agregar(4);

        Filtrator<Integer> pares = n -> n % 2 == 0;
        Iterator<Integer> it = arreglo.filtrar(pares);

        assertTrue(it.hasNext());
        assertEquals(2, it.next());
        assertTrue(it.hasNext());
        assertEquals(4, it.next());
        assertFalse(it.hasNext());
        assertThrows(NoSuchElementException.class, it::next);
    }

    @Test
    @DisplayName("Filtrar en secuencia vacía")
    void filtrarVacio() {
        FiltrableDecorador<String> arreglo = new FiltrableDecorador<>();
        Iterator<String> it = arreglo.filtrar(s -> true);
        assertFalse(it.hasNext());
    }

    @Test
    @DisplayName("Filtrar cuando ningún elemento coincide")
    void filtrarSinCoincidencias() {
        FiltrableDecorador<Integer> arreglo = new FiltrableDecorador<>();
        arreglo.agregar(1);
        arreglo.agregar(3);

        Iterator<Integer> it = arreglo.filtrar(n -> n % 2 == 0);
        assertFalse(it.hasNext());
    }
}
