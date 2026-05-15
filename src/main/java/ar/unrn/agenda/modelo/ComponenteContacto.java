package ar.unrn.agenda.modelo;

/**
 * Define el tipo común para el patrón Composite.
 */
public interface ComponenteContacto {
    
    /**
     * @return la cantidad total de contactos individuales representados.
     */
    int cantidadTotal();
    
    /**
     * Verifica si este componente contiene al contacto especificado.
     * @param contacto el contacto a buscar
     * @return verdadero si está contenido
     */
    boolean contiene(Contacto contacto);
}
