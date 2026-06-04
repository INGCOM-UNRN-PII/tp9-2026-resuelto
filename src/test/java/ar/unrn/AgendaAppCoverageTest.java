package ar.unrn;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

class AgendaAppCoverageTest {

    @Test
    void ejecutarMainCompletaDemostracion() {
        PrintStream salidaOriginal = System.out;
        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(salida, true, StandardCharsets.UTF_8));
            AgendaApp.main(new String[0]);
        } finally {
            System.setOut(salidaOriginal);
        }

        String texto = salida.toString(StandardCharsets.UTF_8);
        assertTrue(texto.contains("DEMOSTRACIÓN AVANZADA: AGENDA UNRN"));
        assertTrue(texto.contains("FIN DE LA DEMOSTRACIÓN"));
        assertTrue(texto.contains("Búsqueda por Estrategia"));
    }
}
