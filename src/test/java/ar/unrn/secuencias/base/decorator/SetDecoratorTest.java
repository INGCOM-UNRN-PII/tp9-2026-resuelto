package ar.unrn.secuencias.base.decorator;

import ar.unrn.secuencias.base.ArregloDinamico;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests para BuscableSet")
public class SetDecoratorTest {

    @Test
    @DisplayName("No permitir elementos duplicados al modificar")
    void noPermitirDuplicados() {
        ArregloDinamico<String> motor = new ArregloDinamico<>();
        motor.agregar("A");
        motor.agregar("B");

        SetDecorador<String> set = new SetDecorador<>(motor);

        // Modificar 0 a "C" está bien
        set.modificar(0, "C");
        assertEquals("C", set.obtener(0));

        // Modificar 0 a "B" (que ya existe en pos 1) debe fallar
        assertThrows(IllegalArgumentException.class, () -> set.modificar(0, "B"));
    }

    @Test
    @DisplayName("Delegación de operaciones al motor decorado")
    void delegacionOperaciones() {
        ArregloDinamico<String> motor = new ArregloDinamico<>();
        motor.agregar("Original");

        SetDecorador<String> set = new SetDecorador<>(motor);

        assertEquals(1, set.largo());
        assertEquals("Original", set.obtener(0));
        assertTrue(set.contiene("Original"));
    }
}
