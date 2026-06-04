package ar.unrn.secuencias.memento;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.Iterator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ArregloPersistenteTest {

    @Test
    void persistirYRestaurarEnMemoria() {
        ArregloPersistente<String> arreglo = new ArregloPersistente<>(new InMemoryMementoStorage());
        arreglo.agregar("a");
        arreglo.agregar("b");
        arreglo.guardarSnapshot("v1");

        arreglo.agregar("c");
        assertEquals(3, arreglo.largo());

        arreglo.restaurarSnapshot("v1");
        assertEquals(List.of("a", "b"), arreglo.comoLista());
    }

    @Test
    void eliminarYValidarSnapshotsEnMemoria() {
        ArregloPersistente<Integer> arreglo = new ArregloPersistente<>(new InMemoryMementoStorage());
        arreglo.agregar(1);
        arreglo.guardarSnapshot("base");
        assertTrue(arreglo.existeSnapshot("base"));

        arreglo.eliminarSnapshot("base");
        assertFalse(arreglo.existeSnapshot("base"));
        assertThrows(MementoPersistenciaException.class, () -> arreglo.restaurarSnapshot("base"));
    }

    @Test
    void persistirEnDisco(@TempDir Path tempDir) {
        FileMementoStorage storage = new FileMementoStorage(tempDir);
        ArregloPersistente<String> arreglo1 = new ArregloPersistente<>(storage);
        arreglo1.agregar("uno");
        arreglo1.agregar("dos");
        arreglo1.guardarSnapshot("en-disco");

        ArregloPersistente<String> arreglo2 = new ArregloPersistente<>(storage);
        arreglo2.restaurarSnapshot("en-disco");
        assertEquals(List.of("uno", "dos"), arreglo2.comoLista());
    }

    @Test
    void validarClavesYNulos(@TempDir Path tempDir) {
        InMemoryMementoStorage memoria = new InMemoryMementoStorage();
        assertThrows(IllegalArgumentException.class, () -> memoria.guardar("", new BloqueSerializado(new byte[]{1})));
        assertThrows(IllegalArgumentException.class, () -> memoria.recuperar(" "));
        assertThrows(NullPointerException.class, () -> memoria.guardar("k", null));

        FileMementoStorage disco = new FileMementoStorage(tempDir);
        assertThrows(IllegalArgumentException.class, () -> disco.existe(""));
        assertThrows(MementoPersistenciaException.class, () -> disco.recuperar("inexistente"));
    }

    @Test
    void serializadorJavaCubreErroresYExito() {
        JavaStateSerializer<EstadoPrueba> serializer = new JavaStateSerializer<>();
        assertThrows(NullPointerException.class, () -> serializer.serializar(null));
        assertThrows(NullPointerException.class, () -> serializer.deserializar(null));

        JavaStateSerializer<EstadoPrueba> okSerializer = new JavaStateSerializer<>();
        BloqueSerializado datos = okSerializer.serializar(new EstadoPrueba("valor"));
        assertEquals("valor", okSerializer.deserializar(datos).valor());
    }

    @Test
    void comportamientoTransparenteComoArregloDinamico() {
        ArregloPersistente<String> arreglo = new ArregloPersistente<>(new InMemoryMementoStorage());
        arreglo.agregar("c");
        arreglo.agregar("a");
        arreglo.agregar("b");
        arreglo.modificar(0, "d");

        assertEquals("d", arreglo.obtener(0));
        assertTrue(arreglo.contiene("a"));
        assertEquals(1, arreglo.indiceDe("a"));
        assertEquals(2, arreglo.ultimoIndiceDe("b"));
        assertTrue(arreglo.contiene(s -> s.startsWith("d")));
        assertEquals(2, arreglo.cuantosCoinciden(s -> s.compareTo("b") >= 0));

        Iterator<String> filtrados = arreglo.filtrar(s -> s.compareTo("b") >= 0).iterator();
        assertEquals("d", filtrados.next());
        assertEquals("b", filtrados.next());
        assertFalse(filtrados.hasNext());

        Iterator<String> ordenados = arreglo.ordenadoPor(String::compareTo).iterator();
        assertEquals("a", ordenados.next());
        assertEquals("b", ordenados.next());
        assertEquals("d", ordenados.next());
    }

    private static final class EstadoPrueba implements EstadoMemento {
        private static final long serialVersionUID = 1L;
        private final String valor;

        private EstadoPrueba(String valor) {
            this.valor = valor;
        }

        private String valor() {
            return valor;
        }
    }
}
