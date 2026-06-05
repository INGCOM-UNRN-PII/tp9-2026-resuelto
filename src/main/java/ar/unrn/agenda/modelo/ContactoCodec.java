package ar.unrn.agenda.modelo;

import ar.unrn.secuencias.memento.ElementoCodec;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.ZoneId;

/**
 * Codificador para persistir y restaurar objetos de tipo Contacto.
 */
public class ContactoCodec implements ElementoCodec<Contacto> {

    private static final String SEPARADOR_CODEC = "::";
    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    public void escribir(Contacto valor, DataOutput out) throws IOException {
        out.writeUTF(valor.formatear(
                "{nombre}" + SEPARADOR_CODEC +
                        "{apellido}" + SEPARADOR_CODEC +
                        "{email}" + SEPARADOR_CODEC +
                        "{nacimiento}"
        ));
    }

    @Override
    public Contacto leer(DataInput in) throws IOException {
        String serializado = in.readUTF();
        String[] partes = serializado.split(SEPARADOR_CODEC, -1);
        
        if (partes.length < 4) {
            throw new IOException("Formato de contacto inválido en disco: " + serializado);
        }
        
        try {
            LocalDate nac = LocalDate.parse(partes[3], FORMATO_FECHA);
            return new Contacto(partes[0], partes[1], partes[2], nac, LocalDate.now(ZoneId.systemDefault()));
        } catch (DateTimeParseException e) {
            throw new IOException("Error al parsear fecha de contacto: " + partes[3], e);
        }
    }
}
