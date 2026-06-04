package ar.unrn.secuencias.memento;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/**
 * Codec explícito para serializar y deserializar un tipo de elemento.
 *
 * @param <T> tipo de elemento.
 */
public interface ElementoCodec<T> {

    /**
     * Escribe un elemento en el stream de salida.
     *
     * @param valor elemento a escribir.
     * @param out   salida binaria.
     *
     * @throws IOException si falla la escritura.
     */
    void escribir(T valor, DataOutput out) throws IOException;

    /**
     * Lee un elemento desde el stream de entrada.
     *
     * @param in entrada binaria.
     *
     * @return elemento leído.
     *
     * @throws IOException si falla la lectura.
     */
    T leer(DataInput in) throws IOException;
}
