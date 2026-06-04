package ar.unrn.excepciones;

import ar.unrn.LoaderApp;
import ar.unrn.agenda.excepciones.ContactoNoEncontradoException;
import ar.unrn.secuencias.excepciones.CapacidadExcedidaException;
import ar.unrn.secuencias.excepciones.ElementoInvalidoException;
import ar.unrn.secuencias.excepciones.ElementoNuloException;
import ar.unrn.secuencias.excepciones.IndiceFueraDeRangoException;
import ar.unrn.secuencias.excepciones.SecuenciaException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ExcepcionesCoverageTest {

    private static final class CheckedFake extends UNRNException {
        private static final long serialVersionUID = 1L;

        private CheckedFake() {
            super();
        }

        private CheckedFake(String message) {
            super(message);
        }

        private CheckedFake(String message, Throwable cause) {
            super(message, cause);
        }

        private CheckedFake(Throwable cause) {
            super(cause);
        }
    }

    private static final class RuntimeFake extends UNRNRuntimeException {
        private static final long serialVersionUID = 1L;

        private RuntimeFake() {
            super();
        }

        private RuntimeFake(String message) {
            super(message);
        }

        private RuntimeFake(String message, Throwable cause) {
            super(message, cause);
        }

        private RuntimeFake(Throwable cause) {
            super(cause);
        }
    }

    @Test
    void cubrirConstructoresBaseYDerivadas() {
        Throwable cause = new IllegalStateException("x");

        assertEquals("m1", new CheckedFake("m1").getMessage());
        assertSame(cause, new CheckedFake(cause).getCause());
        assertSame(cause, new CheckedFake("m2", cause).getCause());
        assertEquals(null, new CheckedFake().getMessage());

        assertEquals("m3", new RuntimeFake("m3").getMessage());
        assertSame(cause, new RuntimeFake(cause).getCause());
        assertSame(cause, new RuntimeFake("m4", cause).getCause());
        assertEquals(null, new RuntimeFake().getMessage());

        assertEquals("no", new ContactoNoEncontradoException("no").getMessage());

        assertEquals("s", new SecuenciaException("s").getMessage());
        assertSame(cause, new SecuenciaException(cause).getCause());
        assertSame(cause, new SecuenciaException("s2", cause).getCause());

        assertEquals("e", new ElementoInvalidoException("e").getMessage());
        assertSame(cause, new ElementoInvalidoException(cause).getCause());
        assertSame(cause, new ElementoInvalidoException("e2", cause).getCause());

        assertTrue(new ElementoNuloException().getMessage().contains("nulo"));
        assertEquals("en", new ElementoNuloException("en").getMessage());
        assertSame(cause, new ElementoNuloException(cause).getCause());
        assertSame(cause, new ElementoNuloException("en2", cause).getCause());

        assertEquals("idx", new IndiceFueraDeRangoException("idx").getMessage());
        assertTrue(new IndiceFueraDeRangoException(3, 1).getMessage().contains("3"));
        assertSame(cause, new IndiceFueraDeRangoException(cause).getCause());
        assertSame(cause, new IndiceFueraDeRangoException("idx2", cause).getCause());

        assertEquals("cap", new CapacidadExcedidaException("cap").getMessage());
        assertSame(cause, new CapacidadExcedidaException(cause).getCause());
        assertSame(cause, new CapacidadExcedidaException("cap2", cause).getCause());

        LoaderApp.InternalLoaderException ex = new LoaderApp.InternalLoaderException("loader", cause);
        assertEquals("loader", ex.getMessage());
        assertSame(cause, ex.getCause());
    }
}
