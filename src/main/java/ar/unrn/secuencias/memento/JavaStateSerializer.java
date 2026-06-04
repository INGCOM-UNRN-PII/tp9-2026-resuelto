package ar.unrn.secuencias.memento;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Objects;

/**
 * Implementación de serialización de estado usando serialización nativa de Java.
 *
 * @param <T> tipo de estado serializable.
 */
public class JavaStateSerializer<T extends EstadoMemento> implements StateSerializer<T> {

    @Override
    public BloqueSerializado serializar(T estado) {
        Objects.requireNonNull(estado, "El estado no puede ser null.");
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);
            oos.writeObject(estado);
            oos.flush();
            return new BloqueSerializado(baos.toByteArray());
        } catch (IOException e) {
            throw new MementoPersistenciaException("No se pudo serializar el estado.", e);
        }
    }

    @SuppressWarnings("unchecked")
    @Override
    public T deserializar(BloqueSerializado datos) {
        Objects.requireNonNull(datos, "Los datos no pueden ser null.");
        try {
            ByteArrayInputStream bais = new ByteArrayInputStream(datos.contenido());
            ObjectInputStream ois = new ObjectInputStream(bais);
            return (T) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new MementoPersistenciaException("No se pudo deserializar el estado.", e);
        }
    }
}
