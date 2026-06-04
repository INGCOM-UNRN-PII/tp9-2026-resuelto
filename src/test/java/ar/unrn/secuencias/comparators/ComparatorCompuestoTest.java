package ar.unrn.secuencias.comparators;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Tests para ComparatorCompuesto")
public class ComparatorCompuestoTest {

    @Test
    @DisplayName("Comparar por múltiples criterios")
    void compararCriteriosMultiples() {
        // Criterio 1: Longitud de cadena
        // Criterio 2: Orden alfabético
        ComparatorCompuesto<String> comp = new ComparatorCompuesto<>(
                Comparator.comparingInt(String::length),
                Comparator.naturalOrder()
        );

        // Misma longitud, decide el natural
        assertTrue(comp.compare("A", "B") < 0);
        assertTrue(comp.compare("B", "A") > 0);

        // Distinta longitud, decide el primero
        assertTrue(comp.compare("AAA", "B") > 0);
        assertTrue(comp.compare("B", "AAA") < 0);

        // Iguales en ambos
        assertEquals(0, comp.compare("ABC", "ABC"));
    }
}
