package ar.unrn.agenda.modelo;

import ar.unrn.agenda.excepciones.ContactoDuplicadoException;
import ar.unrn.secuencias.base.ArregloDinamico;
import ar.unrn.secuencias.interfaces.Indexable;
import ar.unrn.agenda.patrones.RepositorioContactos;
import ar.unrn.agenda.patrones.AdaptadorArregloContactos;
import ar.unrn.agenda.patrones.Ordenador;
import ar.unrn.agenda.patrones.OrdenadorPorNombreApellido;
import ar.unrn.agenda.patrones.OrdenadorPorApellidoNombre;
import ar.unrn.agenda.patrones.OrdenadorPorFechaNacimiento;

/**
 *
 * //TODO: Fix genera; cambio todo y aca tiene que cambiar completamente
 * Gestiona la colección de contactos aplicando los patrones especificados.
 */
public class Agenda {
    private final ArregloDinamico<ContactoComposite> repositorio;
    
    /**
     * Construye una agenda con un repositorio por defecto (Adapter).
     */
    public Agenda() {
        this.repositorio = new ArregloDinamico<ContactoComposite>();
    }
    
    /**
     * Construye una agenda inyectando un repositorio específico.
     * @param repositorio el motor de almacenamiento
     */
    public Agenda(ArregloDinamico<ContactoComposite> repositorio) {
        this.repositorio = repositorio;
    }
    
    /**
     * Agrega un nuevo contacto.
     * @param contacto contacto a agregar
     * @throws ContactoDuplicadoException si ya existe
     */
    public void agregarContacto(Contacto contacto) {
        if (this.repositorio.existe(contacto.obtenerEmail())) {
            throw new ContactoDuplicadoException("El contacto ya existe en la agenda.");
        }
        this.repositorio.agregar(contacto);
    }
    
    /**
     * Elimina un contacto dado su email.
     * @param email el email a eliminar
     * @return verdadero si fue eliminado con éxito
     */
    public boolean eliminarContacto(String email) {
        return this.repositorio.eliminar(email);
    }
    
    /**
     * Busca contactos que contengan el nombre en su nombre o apellido.
     * @param nombre nombre parcial
     * @return listado de coincidencias
     */
    public Indexable<Contacto> buscarContactoPorNombre(String nombre) {
        return this.repositorio.buscarPorNombre(nombre);
    }
    
    /**
     * Obtiene el contacto con el email especificado.
     * @param email el email a buscar
     * @return el contacto
     */
    public Contacto buscarContactoPorEmail(String email) {
        return this.repositorio.obtenerPorEmail(email);
    }
    
    /**
     * Lista todos los contactos ordenados según la estrategia provista.
     * @param ordenador estrategia de ordenamiento a utilizar
     * @return colección ordenada de contactos
     */
    public Indexable<Contacto> listarContactosOrdenados(Ordenador ordenador) {
        return ordenador.ordenar(this.repositorio.todos());
    }
    
    /**
     * Lista los contactos ordenados por nombre y apellido.
     * @return lista ordenada
     */
    public Indexable<Contacto> listarContactosOrdenadosPorNombreApellido() {
        return listarContactosOrdenados(new OrdenadorPorNombreApellido());
    }
    
    /**
     * Lista los contactos ordenados por apellido y nombre.
     * @return lista ordenada
     */
    public Indexable<Contacto> listarContactosOrdenadosPorApellidoNombre() {
        return listarContactosOrdenados(new OrdenadorPorApellidoNombre());
    }
    
    /**
     * Lista los contactos ordenados por fecha de nacimiento.
     * @return lista ordenada
     */
    public Indexable<Contacto> listarContactosOrdenadosPorFechaDeNacimiento() {
        return listarContactosOrdenados(new OrdenadorPorFechaNacimiento());
    }
    
    /**
     * @return el total de contactos en la agenda
     */
    public int cantidadTotalDeContactos() {
        return this.repositorio.cantidad();
    }
    
    /**
     * Verifica si existe un contacto con el email provisto.
     * @param email email a comprobar
     * @return verdadero si existe
     */
    public boolean verificarExistenciaDeContacto(String email) {
        return this.repositorio.existe(email);
    }
    
    /**
     * Vacía completamente la agenda.
     */
    public void limpiarAgenda() {
        this.repositorio.limpiar();
    }
}
