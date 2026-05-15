package ar.unrn.agenda.patrones;

import ar.unrn.agenda.modelo.Contacto;
import ar.unrn.agenda.estructuras.Indexable;

/**
 * Interfaz para aislar el motor de almacenamiento de la Agenda.
 * Actúa como el objetivo (Target) en el patrón Adapter.
 */
public interface RepositorioContactos {
    
    /**
     * Agrega un contacto al repositorio.
     * @param contacto el contacto a agregar
     */
    void agregar(Contacto contacto);
    
    /**
     * Elimina un contacto por su email.
     * @param email el email del contacto
     * @return verdadero si fue eliminado
     */
    boolean eliminar(String email);
    
    /**
     * Verifica si existe un contacto con el email.
     * @param email el email a verificar
     * @return verdadero si existe
     */
    boolean existe(String email);
    
    /**
     * Obtiene un contacto por su email.
     * @param email el email a buscar
     * @return el contacto encontrado
     * @throws ar.unrn.agenda.excepciones.ContactoNoEncontradoException si no existe
     */
    Contacto obtenerPorEmail(String email);
    
    /**
     * Busca contactos que coincidan con un nombre parcial.
     * @param nombre texto a buscar
     * @return una colección con los resultados
     */
    Indexable<Contacto> buscarPorNombre(String nombre);
    
    /**
     * @return todos los contactos almacenados
     */
    Indexable<Contacto> todos();
    
    /**
     * @return la cantidad total de contactos
     */
    int cantidad();
    
    /**
     * Limpia el repositorio por completo.
     */
    void limpiar();
}
