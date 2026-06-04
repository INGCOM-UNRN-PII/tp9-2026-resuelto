package ar.unrn.secuencias.memento;

import ar.unrn.secuencias.base.ArregloDinamico;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MementoEdgeCasesTest {

    @Test
    void snapshotSerializerCubreErroresDeCodec() {
        ElementoCodec<String> fallaAlEscribir = new ElementoCodec<>() {
            @Override
            public void escribir(String valor, DataOutput out) throws IOException {
                throw new IOException("fallo escritura");
            }

            @Override
            public String leer(DataInput in) {
                return "x";
            }
        };
        SnapshotSerializer<String> serializerEscritura =
                new SnapshotSerializer<>(fallaAlEscribir);
        ArregloPersistente.Snapshot<String> snapshot =
                new ArregloPersistente.Snapshot<>();
        snapshot.agregar("a");
        assertThrows(MementoPersistenciaException.class,
                () -> serializerEscritura.serializar(snapshot));

        ElementoCodec<String> fallaAlLeer = new ElementoCodec<>() {
            @Override
            public void escribir(String valor, DataOutput out) {
            }

            @Override
            public String leer(DataInput in) throws IOException {
                throw new IOException("fallo lectura");
            }
        };
        SnapshotSerializer<String> serializerLectura =
                new SnapshotSerializer<>(fallaAlLeer);
        BloqueSerializado largoUno = new BloqueSerializado(new byte[]{0, 0, 0, 1});
        assertThrows(MementoPersistenciaException.class,
                () -> serializerLectura.deserializar(largoUno));

        BloqueSerializado largoNegativo = new BloqueSerializado(new byte[]{-1, -1, -1,
                -1});
        assertThrows(MementoPersistenciaException.class,
                () -> serializerLectura.deserializar(largoNegativo));
    }

    @Test
    void fileMementoStorageCubreRamasDeError(@TempDir Path tempDir) throws IOException {
        Path archivoComoBase = Files.createTempFile(tempDir, "base", ".tmp");
        FileMementoStorage storageInvalido = new FileMementoStorage(archivoComoBase);
        assertThrows(MementoPersistenciaException.class, () ->
                storageInvalido.guardar("clave", new BloqueSerializado(new byte[]{1, 2
                        , 3})));

        FileMementoStorage storage = new FileMementoStorage(tempDir);
        String clave = "clave-dir";
        String nombre = Base64.getUrlEncoder().withoutPadding()
                .encodeToString(clave.getBytes(StandardCharsets.UTF_8)) + ".memento";
        Path ruta = tempDir.resolve(nombre);
        Files.createDirectory(ruta);
        assertThrows(MementoPersistenciaException.class, () -> storage.recuperar(clave));
    }

    @Test
    void arregloPersistenteValidaDependencias() {
        assertThrows(NullPointerException.class,
                () -> new ArregloPersistente<String>(null, CodecsBasicos.STRING));
        assertThrows(NullPointerException.class,
                () -> new ArregloPersistente<>(new InMemoryMementoStorage(),
                        (ElementoCodec<String>) null));
        assertThrows(NullPointerException.class,
                () -> new ArregloPersistente<String>(new InMemoryMementoStorage(),
                        (StateSerializer<ArregloPersistente.Snapshot<String>>) null));
    }

    @Test
    void snapshotCubreConstructoresYCopiaDefensiva() {
        ArregloPersistente.Snapshot<String> snap = new ArregloPersistente.Snapshot<>();
        snap.agregar("a");
        snap.agregar("b");
        assertEquals(2, snap.largo());

        ArregloDinamico<String> copia = snap.elementos();
        copia.modificar(0, "z");
        assertEquals("a", snap.elementos().obtener(0));
    }
}
