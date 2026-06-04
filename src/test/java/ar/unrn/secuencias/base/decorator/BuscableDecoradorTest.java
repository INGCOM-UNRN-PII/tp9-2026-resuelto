package ar.unrn.secuencias.base.decorator;

import ar.unrn.secuencias.base.ArregloDinamico;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Tests para BuscableDecorable")
public class BuscableDecoradorTest {

    @Test
    @DisplayName("Delegación total al objeto decorado")
    void delegacionTotal() {
        ArregloDinamico<String> motor = new ArregloDinamico<>();
        motor.agregar("Elemento");

        BuscableDecorador<String> decorador = new BuscableDecorador<>(motor);

        assertEquals(1, decorador.largo());
        assertEquals("Elemento", decorador.obtener(0));
        assertTrue(decorador.contiene("Elemento"));
        assertTrue(decorador.contiene(s -> s.startsWith("Ele")));
        assertEquals(0, decorador.indiceDe("Elemento"));
        assertEquals(0, decorador.indiceDe(s -> s.contains("men")));
        assertEquals(0, decorador.ultimoIndiceDe("Elemento"));
        assertEquals(0, decorador.ultimoIndiceDe(s -> s.endsWith("to")));
        assertEquals(1, decorador.cuantosCoinciden(s -> true));
        assertTrue(decorador.coincidencias(s -> s.equals("Elemento")).iterator().hasNext());

        Iterator<String> it = decorador.iterator();
        assertTrue(it.hasNext());
        assertEquals("Elemento", it.next());

        decorador.modificar(0, "Nuevo");
        assertEquals("Nuevo", motor.obtener(0));
    }
}
