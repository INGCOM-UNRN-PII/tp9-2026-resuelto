package ar.unrn.secuencias.memento;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/**
 * Codecs básicos reutilizables para tipos comunes.
 */
public final class CodecsBasicos {

    private CodecsBasicos() {
    }

    /**
     * Codec para {@link String}.
     */
    public static final ElementoCodec<String> STRING = new ElementoCodec<>() {
        @Override
        public void escribir(String valor, DataOutput out) throws IOException {
            out.writeUTF(valor);
        }

        @Override
        public String leer(DataInput in) throws IOException {
            return in.readUTF();
        }
    };

    /**
     * Codec para {@link Integer}.
     */
    public static final ElementoCodec<Integer> INTEGER = new ElementoCodec<>() {
        @Override
        public void escribir(Integer valor, DataOutput out) throws IOException {
            out.writeInt(valor);
        }

        @Override
        public Integer leer(DataInput in) throws IOException {
            return in.readInt();
        }
    };
}
