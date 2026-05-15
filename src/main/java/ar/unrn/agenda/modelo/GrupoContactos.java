package ar.unrn.agenda.modelo;

import ar.unrn.agenda.estructuras.ArregloDinamico;

/**
 * Representa una colección nombrada de contactos (Composite).
 */
public class GrupoContactos implements ComponenteContacto {
    private final String nombre;
    private final ArregloDinamico<ComponenteContacto> componentes;
    
    /**
     * Inicializa un grupo de contactos.
     * @param nombre nombre del grupo
     */
    public GrupoContactos(String nombre) {
        this.nombre = nombre;
        this.componentes = new ArregloDinamico<>();
    }
    
    /**
     * Agrega un componente al grupo.
     * @param componente el componente a agregar
     */
    public void agregarComponente(ComponenteContacto componente) {
        this.componentes.agregar(componente);
    }
    
    @Override
    public int cantidadTotal() {
        int total = 0;
        for (int i = 0; i < this.componentes.longitud(); i++) {
            total = total + this.componentes.obtener(i).cantidadTotal();
        }
        return total;
    }
    
    @Override
    public boolean contiene(Contacto contacto) {
        boolean encontrado = false;
        for (int i = 0; i < this.componentes.longitud() && !encontrado; i++) {
            if (this.componentes.obtener(i).contiene(contacto)) {
                encontrado = true;
            }
        }
        return encontrado;
    }
}
