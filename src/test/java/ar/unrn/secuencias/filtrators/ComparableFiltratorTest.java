package ar.unrn.secuencias.filtrators;

import ar.unrn.secuencias.interfaces.Filtrator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests para ComparableFiltrator")
public class ComparableFiltratorTest {

    @Test
    @DisplayName("Debe manejar valores nulos correctamente")
    void testNullSafety() {
        assertThrows(NullPointerException.class, () -> ComparableFiltrator.mayorQue(null));

        Filtrator<String> filtro = ComparableFiltrator.igualA("A");
        assertFalse(filtro.cumple(null));
    }

    @Test
    @DisplayName("Mayor Que: Evalúa correctamente la jerarquía")
    void testMayorQue() {
        Filtrator<Integer> mayorQue10 = ComparableFiltrator.mayorQue(10);
        
        assertTrue(mayorQue10.cumple(15));
        assertFalse(mayorQue10.cumple(10));
        assertFalse(mayorQue10.cumple(5));
    }

    @Test
    @DisplayName("Menor Que: Evalúa correctamente la jerarquía")
    void testMenorQue() {
        Filtrator<String> menorQueM = ComparableFiltrator.menorQue("M");
        
        assertTrue(menorQueM.cumple("A"));
        assertFalse(menorQueM.cumple("M"));
        assertFalse(menorQueM.cumple("Z"));
    }

    @Test
    @DisplayName("Igual A: Evalúa mediante compareTo")
    void testIgualA() {
        Filtrator<Double> igualA5 = ComparableFiltrator.igualA(5.0);
        
        assertTrue(igualA5.cumple(5.0));
        assertFalse(igualA5.cumple(5.1));
        assertFalse(igualA5.cumple(4.9));
    }
}
