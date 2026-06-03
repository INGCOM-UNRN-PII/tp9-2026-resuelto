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
        ArregloDinamico<Integer> motor = new ArregloDinamico<>();
        motor.agregar(1);
        motor.agregar(2);
        motor.agregar(3);
        motor.agregar(4);
        
        FiltrableDecorador<Integer> arreglo = new FiltrableDecorador<>(motor);

        Filtrator<Integer> pares = n -> n % 2 == 0;
        Iterator<Integer> it = arreglo.filtrar(pares).iterator();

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
        ArregloDinamico<String> motor = new ArregloDinamico<>();
        FiltrableDecorador<String> arreglo = new FiltrableDecorador<>(motor);
        Iterator<String> it = arreglo.filtrar(s -> true).iterator();
        assertFalse(it.hasNext());
    }

    @Test
    @DisplayName("Filtrar cuando ningún elemento coincide")
    void filtrarSinCoincidencias() {
        ArregloDinamico<Integer> motor = new ArregloDinamico<>();
        motor.agregar(1);
        motor.agregar(3);
        
        FiltrableDecorador<Integer> arreglo = new FiltrableDecorador<>(motor);

        Iterator<Integer> it = arreglo.filtrar(n -> n % 2 == 0).iterator();
        assertFalse(it.hasNext());
    }
}
