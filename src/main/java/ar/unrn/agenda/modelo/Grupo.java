package ar.unrn.agenda.modelo;

import ar.unrn.secuencias.base.ArregloDinamico;
import ar.unrn.secuencias.interfaces.Expandable;

/**
 * Representa una colección nombrada de contactos (Composite).
 */
public class Grupo implements ContactoComposite {

    private final String nombre;
    private final Expandable<ContactoComposite> miembros;
    
    /**
     * Inicializa un grupo de contactos.
     * @param nombre nombre del grupo
     */
    public Grupo(String nombre) {
        this.nombre = nombre;
        this.miembros = new ArregloDinamico<>();
    }
    
    /**
     * Agrega un componente al grupo.
     * @param componente el componente a agregar
     */
    public void agregarMiembro(ContactoComposite componente) {
        this.miembros.agregar(componente);
    }
    
    @Override
    public int cantidadTotal() {
        int total = 0;
        for (int i = 0; i < this.miembros.largo(); i++) {
            total = total + this.miembros.obtener(i).cantidadTotal();
        }
        return total;
    }
    
    @Override
    public boolean contiene(Contacto contacto) {
        boolean encontrado = false;
        for (int i = 0; i < this.miembros.largo() && !encontrado; i++) {
            if (this.miembros.obtener(i).contiene(contacto)) {
                encontrado = true;
            }
        }
        return encontrado;
    }

    @Override
    public String toString() {
        return "Grupo: " + this.nombre + " con: " + this.miembros.toString();
    }
}
