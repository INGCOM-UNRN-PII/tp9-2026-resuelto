package ar.unrn.agenda.patrones.observer;

import ar.unrn.agenda.modelo.Contacto;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ConsoleLoggerObserverCoverageTest {

    @Test
    void cubrirTodosLosEventosDeLog() {
        ConsoleLoggerObserver observer = new ConsoleLoggerObserver();
        Contacto c = new Contacto("Log", "Tester", "log@test.com",
                LocalDate.of(1990, 1, 1), LocalDate.of(2024, 1, 1));

        PrintStream original = System.out;
        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(salida));
            observer.contactoAgregado(c);
            observer.contactoEliminado(c);
            observer.agendaLimpiada();
        } finally {
            System.setOut(original);
        }

        String texto = salida.toString();
        assertTrue(texto.contains("Nuevo contacto"));
        assertTrue(texto.contains("Contacto eliminado"));
        assertTrue(texto.contains("Agenda vaciada"));
    }
}
