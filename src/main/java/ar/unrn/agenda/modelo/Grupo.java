package ar.unrn.agenda.modelo;

import ar.unrn.secuencias.base.ArregloDinamico;
import ar.unrn.secuencias.interfaces.Buscable;

/**
 * Representa una colección nombrada de contactos o subgrupos, implementando el patrón Composite.
 *
 * <p>Un Grupo actúa como un contenedor de {@link ContactoComposite}, permitiendo
 * organizar la agenda en estructuras jerárquicas. Las operaciones de consulta se
 * delegan recursivamente a sus miembros.</p>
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
     * @contract.pre {@code nombre != null && !nombre.isEmpty()}
     */
    public Grupo(String nombre) {
        this.nombre = nombre;
        this.miembros = new ArregloDinamico<>();
    }

    /**
     * Agrega un nuevo componente (contacto o subgrupo) al grupo.
     *
     * @param componente el componente a integrar al grupo.
     * @contract.pre {@code componente != null}
     * @contract.post {@code cantidadTotal()} se incrementa según el tamaño del componente agregado.
     */
    public void agregarMiembro(ContactoComposite componente) {
        this.miembros.agregar(componente);
    }

    /**
     * Retorna la suma total de contactos individuales contenidos en este grupo y sus subgrupos.
     *
     * @return el número total de contactos hojas en la jerarquía de este grupo.
     */
    @Override
    public int cantidadTotal() {
        int total = 0;
        for(ContactoComposite compuestos: this.miembros){
            total = total + compuestos.cantidadTotal();
        }
        return total;
    }

    /**
     * Verifica de forma recursiva si el contacto especificado pertenece a este grupo.
     *
     * @param contacto el contacto a buscar.
     * @return {@code true} si el contacto es miembro directo o indirecto del grupo.
     */
    @Override
    public boolean contiene(Contacto contacto) {
        boolean encontrado = false;
        for(ContactoComposite compuestos:this.miembros){
            if(compuestos.contiene(contacto)){
                encontrado = true;
            }
        }
        return encontrado;
    }

    /**
     * Retorna una representación textual del grupo, incluyendo su nombre y miembros.
     *
     * @return cadena con el formato "Grupo: [nombre] con: [miembros]".
     */
    @Override
    public String toString() {
        return "Grupo: " + this.nombre + " con: " + this.miembros.toString();
    }
}
