package ar.unrn.secuencias.base;

import ar.unrn.secuencias.excepciones.ConfiguracionInvalidaException;
import ar.unrn.secuencias.excepciones.ElementoNuloException;
import ar.unrn.secuencias.excepciones.IndiceFueraDeRangoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests para ArregloDinamico")
public class ArregloDinamicoTest {

    @Test
    @DisplayName("Crear ArregloDinamico vacío con capacidad por defecto")
    void crearVacioPorDefecto() {
        ArregloDinamico<String> arreglo = new ArregloDinamico<>();
        assertEquals(0, arreglo.largo());
    }

    @Test
    @DisplayName("Crear ArregloDinamico con capacidad inicial válida")
    void crearConCapacidadValida() {
        ArregloDinamico<String> arreglo = new ArregloDinamico<>(10);
        assertEquals(0, arreglo.largo());
    }

    @Test
    @DisplayName("Lanzar excepción al crear con capacidad menor a 1")
    void crearConCapacidadInvalida() {
        assertThrows(ConfiguracionInvalidaException.class,
                () -> new ArregloDinamico<>(0));
        assertThrows(ConfiguracionInvalidaException.class,
                () -> new ArregloDinamico<>(-5));
    }

    @Test
    @DisplayName("Agregar elementos y verificar largo")
    void agregarElementos() {
        ArregloDinamico<Integer> arreglo = new ArregloDinamico<>();
        arreglo.agregar(1);
        arreglo.agregar(2);
        arreglo.agregar(3);
        assertEquals(3, arreglo.largo());
        assertEquals(1, arreglo.obtener(0));
        assertEquals(2, arreglo.obtener(1));
        assertEquals(3, arreglo.obtener(2));
    }

    @Test
    @DisplayName("Lanzar excepción al agregar elemento nulo")
    void agregarElementoNulo() {
        ArregloDinamico<String> arreglo = new ArregloDinamico<>();
        assertThrows(ElementoNuloException.class, () -> arreglo.agregar(null));
    }

    @Test
    @DisplayName("Modificar elemento en posición válida")
    void modificarElementoValido() {
        ArregloDinamico<String> arreglo = new ArregloDinamico<>();
        arreglo.agregar("A");
        arreglo.modificar(0, "B");
        assertEquals("B", arreglo.obtener(0));
    }

    @Test
    @DisplayName("Lanzar excepción al modificar en índice inválido")
    void modificarIndiceInvalido() {
        ArregloDinamico<String> arreglo = new ArregloDinamico<>();
        arreglo.agregar("A");
        assertThrows(IndiceFueraDeRangoException.class, () -> arreglo.modificar(-1, "B"
        ));
        assertThrows(IndiceFueraDeRangoException.class, () -> arreglo.modificar(1, "B"));
    }

    @Test
    @DisplayName("Lanzar excepción al modificar con valor nulo")
    void modificarValorNulo() {
        ArregloDinamico<String> arreglo = new ArregloDinamico<>();
        arreglo.agregar("A");
        assertThrows(ElementoNuloException.class, () -> arreglo.modificar(0, null));
    }

    @Test
    @DisplayName("Remover elemento en posición válida y compactar")
    void removerElementoValido() {
        ArregloDinamico<Integer> arreglo = new ArregloDinamico<>();
        arreglo.agregar(10);
        arreglo.agregar(20);
        arreglo.agregar(30);

        Integer removido = arreglo.remover(1);
        assertEquals(20, removido);
        assertEquals(2, arreglo.largo());
        assertEquals(10, arreglo.obtener(0));
        assertEquals(30, arreglo.obtener(1));
    }

    @Test
    @DisplayName("Lanzar excepción al remover en índice inválido")
    void removerIndiceInvalido() {
        ArregloDinamico<String> arreglo = new ArregloDinamico<>();
        arreglo.agregar("A");
        assertThrows(IndiceFueraDeRangoException.class, () -> arreglo.remover(-1));
        assertThrows(IndiceFueraDeRangoException.class, () -> arreglo.remover(1));
    }

    @Test
    @DisplayName("Verificar si contiene un elemento")
    void verificarContiene() {
        ArregloDinamico<String> arreglo = new ArregloDinamico<>();
        arreglo.agregar("Test");
        assertTrue(arreglo.contiene("Test"));
        assertFalse(arreglo.contiene("Otro"));
    }

    @Test
    @DisplayName("Obtener índice de un elemento")
    void obtenerIndiceDe() {
        ArregloDinamico<String> arreglo = new ArregloDinamico<>();
        arreglo.agregar("A");
        arreglo.agregar("B");
        arreglo.agregar("A");
        assertEquals(0, arreglo.indiceDe("A"));
        assertEquals(1, arreglo.indiceDe("B"));
        assertEquals(-1, arreglo.indiceDe("C"));
    }

    @Test
    @DisplayName("Obtener último índice de un elemento")
    void obtenerUltimoIndiceDe() {
        ArregloDinamico<String> arreglo = new ArregloDinamico<>();
        arreglo.agregar("A");
        arreglo.agregar("B");
        arreglo.agregar("A");
        assertEquals(2, arreglo.ultimoIndiceDe("A"));
        assertEquals(1, arreglo.ultimoIndiceDe("B"));
        assertEquals(-1, arreglo.ultimoIndiceDe("C"));
    }

    @Test
    @DisplayName("Iterar sobre los elementos")
    void iterarElementos() {
        ArregloDinamico<Integer> arreglo = new ArregloDinamico<>();
        arreglo.agregar(1);
        arreglo.agregar(2);

        Iterator<Integer> it = arreglo.iterator();
        assertTrue(it.hasNext());
        assertEquals(1, it.next());
        assertTrue(it.hasNext());
        assertEquals(2, it.next());
        assertFalse(it.hasNext());
        assertThrows(NoSuchElementException.class, it::next);
    }

    @Test
    @DisplayName("Expansion exponencial del arreglo")
    void expansionExponencial() {
        // La capacidad inicial por defecto es 8
        ArregloDinamico<Integer> arreglo = new ArregloDinamico<>(2);
        arreglo.agregar(1);
        arreglo.agregar(2);
        // Debería expandirse aquí
        arreglo.agregar(3);
        assertEquals(3, arreglo.largo());
        assertEquals(1, arreglo.obtener(0));
        assertEquals(2, arreglo.obtener(1));
        assertEquals(3, arreglo.obtener(2));
    }

    @Test
    @DisplayName("Constructor desde arreglo (copia defensiva)")
    void constructorDesdeArreglo() {
        Integer[] nums = {1, 2, 3};
        ArregloDinamico<Integer> arreglo = new ArregloDinamico<>(nums);
        assertEquals(3, arreglo.largo());
        nums[0] = 99; // Cambiar el original no debe afectar a la copia
        assertEquals(1, arreglo.obtener(0));
    }

    @Test
    @DisplayName("Verificar contiene con criterio")
    void contieneCriterio() {
        ArregloDinamico<Integer> arreglo = new ArregloDinamico<>();
        arreglo.agregar(10);
        assertTrue(arreglo.contiene(n -> n > 5));
        assertFalse(arreglo.contiene(n -> n > 15));
    }

    @Test
    @DisplayName("Contar coincidencias con criterio")
    void contarCoincidencias() {
        ArregloDinamico<Integer> arreglo = new ArregloDinamico<>();
        arreglo.agregar(10);
        arreglo.agregar(20);
        arreglo.agregar(30);
        assertEquals(2, arreglo.cuantosCoinciden(n -> n >= 20));
        assertEquals(0, arreglo.cuantosCoinciden(n -> n < 0));
    }

    @Test
    @DisplayName("Indices con criterio")
    void indicesCriterio() {
        ArregloDinamico<Integer> arreglo = new ArregloDinamico<>();
        arreglo.agregar(10);
        arreglo.agregar(20);
        arreglo.agregar(10);
        assertEquals(0, arreglo.indiceDe(n -> n == 10));
        assertEquals(2, arreglo.ultimoIndiceDe(n -> n == 10));
    }
}
