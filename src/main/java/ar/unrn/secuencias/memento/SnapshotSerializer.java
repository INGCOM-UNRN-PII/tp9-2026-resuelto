package ar.unrn.secuencias.memento;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Objects;

/**
 * Serializador explícito para snapshots de {@link ArregloPersistente}.
 *
 * @param <T> tipo de elemento del snapshot.
 */
public class SnapshotSerializer<T> implements StateSerializer<ArregloPersistente.Snapshot<T>> {

    private final ElementoCodec<T> codec;

    /**
     * Crea un serializador de snapshots usando un codec de elemento.
     *
     * @param codec codec de elementos.
     */
    public SnapshotSerializer(ElementoCodec<T> codec) {
        this.codec = Objects.requireNonNull(codec, "El codec no puede ser null.");
    }

    @Override
    public BloqueSerializado serializar(ArregloPersistente.Snapshot<T> estado) {
        Objects.requireNonNull(estado, "El estado no puede ser null.");
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            DataOutputStream out = new DataOutputStream(baos);
            out.writeInt(estado.largo());
            for (T elemento : estado.elementos()) {
                codec.escribir(elemento, out);
            }
            out.flush();
            return new BloqueSerializado(baos.toByteArray());
        } catch (IOException e) {
            throw new MementoPersistenciaException("No se pudo serializar el snapshot" +
                    ".", e);
        }
    }

    @Override
    public ArregloPersistente.Snapshot<T> deserializar(BloqueSerializado datos) {
        Objects.requireNonNull(datos, "Los datos no pueden ser null.");
        try {
            DataInputStream in =
                    new DataInputStream(new ByteArrayInputStream(datos.contenido()));
            int largo = in.readInt();
            if (largo < 0) {
                throw new MementoPersistenciaException("El bloque serializado contiene" +
                        " largo inválido.");
            }
            ArregloPersistente.Snapshot<T> snapshot =
                    new ArregloPersistente.Snapshot<>();
            for (int i = 0; i < largo; i++) {
                snapshot.agregar(codec.leer(in));
            }
            return snapshot;
        } catch (IOException e) {
            throw new MementoPersistenciaException("No se pudo deserializar el " +
                    "snapshot.", e);
        }
    }
}
