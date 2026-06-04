package ar.unrn.secuencias.memento;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Implementación de almacenamiento de mementos en memoria.
 */
public class InMemoryMementoStorage implements MementoStorage {

    private final Map<String, BloqueSerializado> snapshots = new HashMap<>();

    @Override
    public void guardar(String clave, BloqueSerializado datos) {
        validarClave(clave);
        Objects.requireNonNull(datos, "Los datos no pueden ser null.");
        snapshots.put(clave, new BloqueSerializado(datos.contenido()));
    }

    @Override
    public BloqueSerializado recuperar(String clave) {
        validarClave(clave);
        BloqueSerializado datos = snapshots.get(clave);
        if (datos == null) {
            throw new MementoPersistenciaException("No existe snapshot para la clave: "
                    + clave);
        }
        return new BloqueSerializado(datos.contenido());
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
