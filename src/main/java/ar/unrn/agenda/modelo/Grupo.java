package ar.unrn.agenda.modelo;

import ar.unrn.secuencias.base.ArregloDinamico;

/**
 * Representa una colección nombrada de contactos o subgrupos, implementando el patrón
 * Composite.
 *
 * <p>Un Grupo actúa como un contenedor de {@link ContactoComposite}, permitiendo
 * organizar la agenda en estructuras jerárquicas. Las operaciones de consulta se delegan
 * recursivamente a sus miembros.</p>
 */
public class Grupo implements ContactoComposite {

    /**
     * El nombre identificador del grupo.
     */
    private final String nombre;

    /**
     * La colección de miembros (contactos o subgrupos) que integran este grupo.
     */
    private final ArregloDinamico<ContactoComposite> miembros;

    /**
     * Inicializa un nuevo grupo vacío con el nombre especificado.
     *
     * @param nombre el nombre que identifica al grupo.
     *
     * @contract.pre {@code nombre != null && !nombre.isEmpty()}
     */
    public Grupo(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre del grupo no puede estar " +
                    "vacío.");
        }
        this.nombre = nombre;
        this.miembros = new ArregloDinamico<>();
    }

    /**
     * Agrega un nuevo componente (contacto o subgrupo) al grupo.
     *
     * @param componente el componente a integrar al grupo.
     *
     * @contract.pre {@code componente != null}
     * @contract.post {@code cantidadTotal()} se incrementa según el tamaño del
     * componente agregado.
     */
    public void agregarMiembro(ContactoComposite componente) {
        if (componente == null) {
            throw new IllegalArgumentException("El componente a agregar no puede ser " +
                    "nulo.");
        }
        this.miembros.agregar(componente);
    }

    /**
     * Elimina un componente del grupo.
     *
     * @param componente el componente a eliminar.
     *
     * @return {@code true} si el componente fue encontrado y eliminado.
     */
    public boolean removerMiembro(ContactoComposite componente) {
        int indice = miembros.indiceDe(componente);
        if (indice != -1) {
            miembros.remover(indice);
            return true;
        }
        return false;
    }

    /**
     * Retorna el nombre del grupo.
     *
     * @return el nombre identificador.
     */
    @Override
    public String obtenerNombre() {
        return this.nombre;
    }

    /**
     * Retorna la suma total de contactos individuales contenidos en este grupo y sus
     * subgrupos.
     *
     * @return el número total de contactos hojas en la jerarquía de este grupo.
     */
    @Override
    public int cantidadTotal() {
        int total = 0;
        for (ContactoComposite compuestos : this.miembros) {
            total = total + compuestos.cantidadTotal();
        }
        return total;
    }

    /**
     * Verifica de forma recursiva si el contacto especificado pertenece a este grupo.
     *
     * <p>Utiliza cortocircuito: se detiene en la primera coincidencia encontrada.</p>
     *
     * @param contacto el contacto a buscar.
     *
     * @return {@code true} si el contacto es miembro directo o indirecto del grupo.
     */
    @Override
    public boolean contiene(Contacto contacto) {
        for (ContactoComposite compuestos : this.miembros) {
            if (compuestos.contiene(contacto)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Retorna una representación textual del grupo, incluyendo su nombre y miembros.
     *
     * @return cadena con el formato "Grupo: [nombre] con: [miembros]".
     */
    @Override
    public String toString() {
        return "Grupo: " + this.nombre + " con " + this.miembros.largo() + " miembros " +
                "directos";
    }
}
