package ar.unrn.secuencias.memento;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Implementación de almacenamiento de mementos en memoria.
 */
public class InMemoryMementoStorage implements MementoStorage {

    private final Map<String, byte[]> snapshots = new HashMap<>();

    @Override
    public void guardar(String clave, byte[] datos) {
        validarClave(clave);
        Objects.requireNonNull(datos, "Los datos no pueden ser null.");
        snapshots.put(clave, Arrays.copyOf(datos, datos.length));
    }

    @Override
    public byte[] recuperar(String clave) {
        validarClave(clave);
        byte[] datos = snapshots.get(clave);
        if (datos == null) {
            throw new MementoPersistenciaException("No existe snapshot para la clave: " + clave);
        }
        return Arrays.copyOf(datos, datos.length);
    }

    @Override
    public boolean existe(String clave) {
        validarClave(clave);
        return snapshots.containsKey(clave);
    }

    @Override
    public void eliminar(String clave) {
        validarClave(clave);
        snapshots.remove(clave);
    }

    private void validarClave(String clave) {
        if (clave == null || clave.isBlank()) {
            throw new IllegalArgumentException("La clave no puede ser null ni vacía.");
        }
    }
}
