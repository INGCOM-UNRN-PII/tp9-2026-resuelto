package ar.unrn.secuencias.memento;

import java.util.Arrays;
import java.util.Objects;

/**
 * Representa un bloque de datos serializados del módulo memento.
 */
public final class BloqueSerializado {

    private final byte[] contenido;

    /**
     * Crea un bloque serializado a partir de bytes.
     *
     * @param contenido bytes serializados.
     */
    public BloqueSerializado(byte[] contenido) {
        Objects.requireNonNull(contenido, "El contenido no puede ser null.");
        this.contenido = Arrays.copyOf(contenido, contenido.length);
    }

    /**
     * Devuelve una copia defensiva de los bytes del bloque.
     *
     * @return bytes serializados.
     */
    public byte[] contenido() {
        return Arrays.copyOf(contenido, contenido.length);
    }
}
