package ar.unrn.agenda.modelo;

/**
 * Define el contrato base para componentes del patrón Composite en el sistema de
 * agenda.
 *
 * <p>Esta interfaz permite tratar de forma uniforme tanto a contactos individuales
 * como a grupos de contactos. Define las operaciones básicas de agregación y consulta de
 * pertenencia que deben ser implementadas por todos los nodos del árbol.</p>
 */
public interface ContactoComposite {

    /**
     * Retorna el nombre identificador del componente.
     *
     * @return el nombre del grupo o el nombre completo del contacto.
     */
    String obtenerNombre();

    /**
     * Retorna la cantidad total de contactos individuales representados por este
     * componente.
     *
     * <p>Si el componente es una hoja (Contacto), retorna 1. Si es un nodo
     * compuesto (Grupo), retorna la suma recursiva de los totales de sus miembros.</p>
     *
     * @return la cantidad total de contactos individuales (>= 0).
     *
     * @contract.post result >= 0
     */
    int cantidadTotal();

    /**
     * Verifica si este componente (o cualquiera de sus descendientes) contiene al
     * contacto especificado.
     *
     * <p>La búsqueda se realiza basándose en la identidad del contacto (email).</p>
     *
     * @param contacto el contacto a buscar dentro de la estructura.
     *
     * @return {@code true} si el contacto está contenido en este componente o en sus
     * subcomponentes.
     *
     * @contract.pre {@code contacto != null}
     */
    boolean contiene(Contacto contacto);
}
