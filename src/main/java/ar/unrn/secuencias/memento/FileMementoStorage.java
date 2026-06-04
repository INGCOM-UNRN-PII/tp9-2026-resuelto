package ar.unrn.secuencias.memento;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.Objects;

/**
 * Implementación de almacenamiento de mementos en archivos.
 */
public class FileMementoStorage implements MementoStorage {

    private final Path directorioBase;

    /**
     * Crea un almacenamiento persistente en el directorio indicado.
     *
     * @param directorioBase directorio raíz donde se guardan snapshots.
     */
    public FileMementoStorage(Path directorioBase) {
        this.directorioBase = Objects.requireNonNull(directorioBase, "El directorio " +
                "base no puede ser null.");
    }

    @Override
    public void guardar(String clave, BloqueSerializado datos) {
        validarClave(clave);
        Objects.requireNonNull(datos, "Los datos no pueden ser null.");
        Path archivo = ruta(clave);
        try {
            Files.createDirectories(directorioBase);
            Files.write(archivo, datos.contenido());
        } catch (IOException e) {
            throw new MementoPersistenciaException("No se pudo guardar el snapshot: " + clave, e);
        }
    }

    @Override
    public BloqueSerializado recuperar(String clave) {
        validarClave(clave);
        Path archivo = ruta(clave);
        if (!Files.exists(archivo)) {
            throw new MementoPersistenciaException("No existe snapshot para la clave: "
                    + clave);
        }
        try {
            return new BloqueSerializado(Files.readAllBytes(archivo));
        } catch (IOException e) {
            throw new MementoPersistenciaException("No se pudo leer el snapshot: " + clave, e);
        }
    }

    @Override
    public boolean existe(String clave) {
        validarClave(clave);
        return Files.exists(ruta(clave));
    }

    @Override
    public void eliminar(String clave) {
        validarClave(clave);
        try {
            Files.deleteIfExists(ruta(clave));
        } catch (IOException e) {
            throw new MementoPersistenciaException("No se pudo eliminar el snapshot: " + clave, e);
        }
    }

    private Path ruta(String clave) {
        String nombre = Base64.getUrlEncoder().withoutPadding()
                .encodeToString(clave.getBytes(StandardCharsets.UTF_8));
        return directorioBase.resolve(nombre + ".memento");
    }

    private void validarClave(String clave) {
        if (clave == null || clave.isBlank()) {
            throw new IllegalArgumentException("La clave no puede ser null ni vacía.");
        }
    }
}
