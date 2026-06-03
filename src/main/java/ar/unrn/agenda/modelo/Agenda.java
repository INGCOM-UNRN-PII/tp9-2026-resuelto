package ar.unrn.agenda.modelo;

import ar.unrn.agenda.excepciones.ContactoDuplicadoException;
import ar.unrn.secuencias.base.ArregloDinamico;
import ar.unrn.secuencias.interfaces.Indexable;

/**
 * Gestiona la colección de contactos aplicando los patrones especificados.
 *
 * <p>La agenda mantiene una colección de contactos individuales accesibles por email.
 * Garantiza la unicidad de emails y proporciona operaciones básicas de búsqueda
 * y gestión de la colección.</p>
 */
public class Agenda {
    /**
     * Almacenamiento central de contactos.
     */
    private final ArregloDinamico<ContactoComposite> repositorio;
    
    /**
     * Construye una agenda vacía con un repositorio por defecto.
     *
     * @contract.post cantidadTotalDeContactos() == 0
     */
    public Agenda() {
        this.repositorio = new ArregloDinamico<ContactoComposite>();
    }
    
    /**
     * Construye una agenda inyectando un repositorio específico.
     *
     * <p>Permite personalizar la estrategia de almacenamiento de contactos.</p>
     *
     * @param repositorio el motor de almacenamiento a utilizar.
     * @contract.pre repositorio != null
     * @contract.post cantidadTotalDeContactos() == repositorio.largo()
     */
    public Agenda(ArregloDinamico<ContactoComposite> repositorio) {
        this.repositorio = repositorio;
    }
    
    /**
     * Agrega un nuevo contacto a la agenda.
     *
     * <p>Verifica que no exista otro contacto con el mismo email antes de agregar.</p>
     *
     * @param contacto el contacto a agregar (no null).
     * @throws ContactoDuplicadoException si un contacto con este email ya existe.
     * @contract.pre contacto != null && !verificarExistenciaDeContacto(contacto.obtenerEmail())
     * @contract.post verificarExistenciaDeContacto(contacto.obtenerEmail())
     *               && cantidadTotalDeContactos() == old.cantidadTotalDeContactos() + 1
     */
    public void agregarContacto(Contacto contacto) {
        if (existe(contacto.obtenerEmail())) {
            throw new ContactoDuplicadoException("El contacto ya existe en la agenda.");
        }
        this.repositorio.agregar(contacto);
    }
    
    /**
     * Elimina un contacto identificado por su email.
     *
     * <p>Busca linealmente el contacto con el email especificado y lo remueve
     * si existe, manteniendo la integridad de la colección.</p>
     *
     * @param email el email del contacto a eliminar.
     * @return true si el contacto fue encontrado y eliminado; false en caso contrario.
     * @contract.post si retorna true: !verificarExistenciaDeContacto(email)
     *               && cantidadTotalDeContactos() == old.cantidadTotalDeContactos() - 1
     */
    public boolean eliminarContacto(String email) {
        for (int i = 0; i < this.repositorio.largo(); i++) {
            ContactoComposite contacto = this.repositorio.obtener(i);
            if (contacto instanceof Contacto c && c.obtenerEmail().equals(email)) {
                this.repositorio.remover(i);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Obtiene un contacto específico a partir de su email.
     *
     * <p>Realiza una búsqueda lineal de contactos hasta encontrar uno
     * cuyo email coincida exactamente.</p>
     *
     * @param email el email del contacto a buscar.
     * @return el contacto con el email especificado, o null si no existe.
     * @contract.pre email != null
     */
    public Contacto buscarContactoPorEmail(String email) {
        for (int i = 0; i < this.repositorio.largo(); i++) {
            ContactoComposite contacto = this.repositorio.obtener(i);
            if (contacto instanceof Contacto c && c.obtenerEmail().equals(email)) {
                return c;
            }
        }
        return null;
    }
    
    /**
     * Obtiene la cantidad total de contactos almacenados en la agenda.
     *
     * @return el número de contactos (>= 0).
     */
    public int cantidadTotalDeContactos() {
        return this.repositorio.largo();
    }
    
    /**
     * Verifica si existe un contacto con el email especificado.
     *
     * <p>Realiza una búsqueda de existencia sin retornar el objeto.</p>
     *
     * @param email el email a verificar.
     * @return true si existe un contacto con este email; false en caso contrario.
     * @contract.pre email != null
     */
    public boolean verificarExistenciaDeContacto(String email) {
        return existe(email);
    }

    /**
     * Verifica la existencia de un contacto por email (método interno).
     *
     * <p>Implementación interna de búsqueda lineal que itera sobre el repositorio
     * hasta encontrar un contacto con el email especificado o llegar al final.</p>
     *
     * @param email el email a buscar.
     * @return true si existe un contacto con este email; false en caso contrario.
     * @contract.pre email != null
     */
    private boolean existe(String email) {
        for (int i = 0; i < this.repositorio.largo(); i++) {
            ContactoComposite contacto = this.repositorio.obtener(i);
            if (contacto instanceof Contacto c && c.obtenerEmail().equals(email)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Obtiene una vista ordenada de los contactos por nombre y apellido.
     *
     * <p>Retorna una nueva secuencia con los contactos ordenados primero por
     * nombre y luego por apellido, sin modificar el repositorio original.</p>
     *
     * @return un ArregloDinamico con los contactos ordenados por nombre y apellido.
     */
    public ArregloDinamico<Contacto> listarContactosOrdenadosPorNombreApellido() {
        return obtenerContactosOrdenados(Contacto.porNombre());
    }

    /**
     * Obtiene una vista ordenada de los contactos por apellido y nombre.
     *
     * <p>Retorna una nueva secuencia con los contactos ordenados primero por
     * apellido y luego por nombre, sin modificar el repositorio original.</p>
     *
     * @return un ArregloDinamico con los contactos ordenados por apellido y nombre.
     */
    public ArregloDinamico<Contacto> listarContactosOrdenadosPorApellidoNombre() {
        return obtenerContactosOrdenados(Contacto.porApellido());
    }

    /**
     * Obtiene una vista ordenada de los contactos por fecha de nacimiento.
     *
     * <p>Retorna una nueva secuencia con los contactos ordenados cronológicamente
     * por fecha de nacimiento (de más antiguo a más reciente).</p>
     *
     * @return un ArregloDinamico con los contactos ordenados por fecha de nacimiento.
     */
    public ArregloDinamico<Contacto> listarContactosOrdenadosPorFechaDeNacimiento() {
        return obtenerContactosOrdenados(Contacto.porFechaNacimiento());
    }

    /**
     * Método interno que obtiene contactos ordenados según un comparador.
     *
     * <p>Extrae todos los contactos del repositorio, los ordena usando el
     * comparador proporcionado mediante ordenamiento por inserción, y
     * retorna una nueva secuencia con el resultado.</p>
     *
     * @param comparador el criterio de ordenamiento a aplicar.
     * @return un ArregloDinamico con los contactos ordenados.
     */
    private ArregloDinamico<Contacto> obtenerContactosOrdenados(java.util.Comparator<Contacto> comparador) {
        ArregloDinamico<Contacto> contactos = new ArregloDinamico<>();
        
        for (int i = 0; i < this.repositorio.largo(); i++) {
            ContactoComposite elemento = this.repositorio.obtener(i);
            if (elemento instanceof Contacto c) {
                contactos.agregar(c);
            }
        }
        
        ordenarPorInsercion(contactos, comparador);
        return contactos;
    }

    /**
     * Ordena in-place una secuencia de contactos usando el algoritmo de inserción.
     *
     * <p>Algoritmo estable que recorre la secuencia e inserta cada elemento
     * en la posición correcta respecto a los elementos ya ordenados.</p>
     *
     * @param arreglo la secuencia a ordenar.
     * @param comparador el criterio de comparación.
     */
    private void ordenarPorInsercion(ArregloDinamico<Contacto> arreglo, java.util.Comparator<Contacto> comparador) {
        for (int i = 1; i < arreglo.largo(); i++) {
            Contacto clave = arreglo.obtener(i);
            int j = i - 1;
            
            while (j >= 0 && comparador.compare(arreglo.obtener(j), clave) > 0) {
                arreglo.modificar(j + 1, arreglo.obtener(j));
                j--;
            }
            
            arreglo.modificar(j + 1, clave);
        }
    }

    /**
     * Vacía completamente la agenda eliminando todos los contactos.
     *
     * <p>Remueve iterativamente elementos desde el inicio hasta que la agenda
     * queda sin contactos.</p>
     *
     * @contract.post cantidadTotalDeContactos() == 0
     */
    public void limpiarAgenda() {
        while (this.repositorio.largo() > 0) {
            this.repositorio.remover(0);
        }
    }
}
