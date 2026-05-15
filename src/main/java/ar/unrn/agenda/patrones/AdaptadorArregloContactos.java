package ar.unrn.agenda.patrones;

import ar.unrn.agenda.modelo.Contacto;
import ar.unrn.agenda.estructuras.ArregloDinamico;
import ar.unrn.agenda.estructuras.Indexable;
import ar.unrn.agenda.estructuras.ListaIndexable;
import ar.unrn.agenda.excepciones.ContactoNoEncontradoException;

/**
 * Adaptador de Objetos para utilizar ArregloDinamico como RepositorioContactos.
 */
public class AdaptadorArregloContactos implements RepositorioContactos {
    private final ArregloDinamico<Contacto> arreglo;
    
    /**
     * Inicializa el adaptador con un nuevo ArregloDinamico.
     */
    public AdaptadorArregloContactos() {
        this.arreglo = new ArregloDinamico<>();
    }
    
    @Override
    public void agregar(Contacto contacto) {
        this.arreglo.agregar(contacto);
    }
    
    @Override
    public boolean eliminar(String email) {
        boolean eliminado = false;
        int indice = -1;
        for (int i = 0; i < this.arreglo.longitud() && indice == -1; i++) {
            if (this.arreglo.obtener(i).tieneEmail(email)) {
                indice = i;
            }
        }
        if (indice != -1) {
            this.arreglo.eliminarEn(indice);
            eliminado = true;
        }
        return eliminado;
    }
    
    @Override
    public boolean existe(String email) {
        boolean existe = false;
        for (int i = 0; i < this.arreglo.longitud() && !existe; i++) {
            if (this.arreglo.obtener(i).tieneEmail(email)) {
                existe = true;
            }
        }
        return existe;
    }
    
    @Override
    public Contacto obtenerPorEmail(String email) {
        Contacto encontrado = null;
        for (int i = 0; i < this.arreglo.longitud() && encontrado == null; i++) {
            Contacto actual = this.arreglo.obtener(i);
            if (actual.tieneEmail(email)) {
                encontrado = actual;
            }
        }
        if (encontrado == null) {
            throw new ContactoNoEncontradoException("No se encontró el contacto con email: " + email);
        }
        return encontrado;
    }
    
    @Override
    public Indexable<Contacto> buscarPorNombre(String nombre) {
        ListaIndexable<Contacto> resultados = new ListaIndexable<>();
        for (int i = 0; i < this.arreglo.longitud(); i++) {
            Contacto actual = this.arreglo.obtener(i);
            if (actual.contieneNombre(nombre)) {
                resultados.agregar(actual);
            }
        }
        return resultados;
    }
    
    @Override
    public Indexable<Contacto> todos() {
        ListaIndexable<Contacto> resultados = new ListaIndexable<>();
        for (int i = 0; i < this.arreglo.longitud(); i++) {
            resultados.agregar(this.arreglo.obtener(i));
        }
        return resultados;
    }
    
    @Override
    public int cantidad() {
        return this.arreglo.longitud();
    }
    
    @Override
    public void limpiar() {
        this.arreglo.limpiar();
    }
}
