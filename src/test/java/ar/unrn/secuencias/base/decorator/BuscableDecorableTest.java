package ar.unrn.secuencias.base.decorator;

import ar.unrn.secuencias.base.ArregloDinamico;
import ar.unrn.secuencias.base.decorator.abstracto.BuscableDecorable;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests para BuscableDecorable")
public class BuscableDecorableTest {

    @Test
    @DisplayName("Delegación total al objeto decorado")
    void delegacionTotal() {
        ArregloDinamico<String> motor = new ArregloDinamico<>();
        motor.agregar("Elemento");
        
        BuscableDecorable<String> decorador = new BuscableDecorable<>(motor);
        
        assertEquals(1, decorador.largo());
        assertEquals("Elemento", decorador.obtener(0));
        assertTrue(decorador.contiene("Elemento"));
        assertEquals(0, decorador.indiceDe("Elemento"));
        assertEquals(0, decorador.ultimoIndiceDe("Elemento"));
        assertEquals(1, decorador.cuantosCoinciden(s -> true));
        
        Iterator<String> it = decorador.iterator();
        assertTrue(it.hasNext());
        assertEquals("Elemento", it.next());
        
        decorador.modificar(0, "Nuevo");
        assertEquals("Nuevo", motor.obtener(0));
    }
}
