package ar.unrn.secuencias.filtrators;

import ar.unrn.secuencias.interfaces.Filtrator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests para Filtradores Lógicos")
public class FiltratorsTest {

    @Test
    @DisplayName("AndFiltrator: Ambos deben cumplir")
    void andFiltrator() {
        Filtrator<Integer> mayorQue10 = n -> n > 10;
        Filtrator<Integer> par = n -> n % 2 == 0;
        AndFiltrator<Integer> and = new AndFiltrator<>(mayorQue10, par);

        assertTrue(and.cumple(12));
        assertFalse(and.cumple(11));
        assertFalse(and.cumple(8));
    }

    @Test
    @DisplayName("OrFiltrator: Al menos uno debe cumplir")
    void orFiltrator() {
        Filtrator<Integer> mayorQue10 = n -> n > 10;
        Filtrator<Integer> par = n -> n % 2 == 0;
        OrFiltrator<Integer> or = new OrFiltrator<>(mayorQue10, par);

        assertTrue(or.cumple(12));
        assertTrue(or.cumple(11));
        assertTrue(or.cumple(8));
        assertFalse(or.cumple(7));
    }

    @Test
    @DisplayName("NotFiltrator: Niega el resultado")
    void notFiltrator() {
        Filtrator<Integer> par = n -> n % 2 == 0;
        NotFiltrator<Integer> impar = new NotFiltrator<>(par);

        assertTrue(impar.cumple(3));
        assertFalse(impar.cumple(4));
    }

    @Test
    @DisplayName("Lanzar excepción con filtros nulos")
    void filtrosNulos() {
        assertThrows(NullPointerException.class, () -> new AndFiltrator<>(null,
                n -> true));
        assertThrows(NullPointerException.class, () -> new OrFiltrator<>(n -> true,
                null));
        assertThrows(NullPointerException.class, () -> new NotFiltrator<>(null));
    }
}
