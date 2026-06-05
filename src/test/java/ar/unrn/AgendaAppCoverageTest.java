package ar.unrn;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertNotNull;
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
        assertTrue(texto.contains("Memento sobre carga grande"));

        Matcher matcher = Pattern.compile("Contactos cargados: (\\d+)").matcher(texto);
        assertTrue(matcher.find());
        assertNotNull(matcher.group(1));
        assertTrue(Integer.parseInt(matcher.group(1)) > 2000);
    }
}
