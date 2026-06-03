package ar.unrn.agenda.modelo;

import ar.unrn.agenda.excepciones.ContactoDuplicadoException;
import ar.unrn.agenda.patrones.adapter.Repositorio;
import ar.unrn.agenda.patrones.adapter.RepositorioAdapter;
import ar.unrn.agenda.patrones.observer.AgendaObserver;
import ar.unrn.agenda.patrones.strategy.BusquedaStrategy;
import ar.unrn.agenda.patrones.visitor.AgendaVisitor;
import ar.unrn.secuencias.base.ArregloDinamico;
import ar.unrn.secuencias.base.decorator.FiltrableDecorador;
import ar.unrn.secuencias.base.decorator.OrdenableDecorator;
import ar.unrn.secuencias.comparators.ComparatorCompuesto;
import ar.unrn.secuencias.interfaces.Filtrable;
import ar.unrn.secuencias.interfaces.Filtrator;
import java.util.Iterator;
import java.util.Objects;

/**
 * Gestiona la colección de contactos aplicando los patrones especificados.
 * Implementa el patrón Observer (Sujeto) y permite visitas (Visitor).
 */
public class Agenda implements Iterable<Contacto> {

    /**
     * Motor de almacenamiento desacoplado mediante el patrón Adapter.
     */
    private final Repositorio<Contacto> contactos;

    /**
     * Lista de observadores interesados en cambios en la agenda.
     */
    private final ArregloDinamico<AgendaObserver> observadores;

    /**
     * Construye una agenda vacía con un repositorio por defecto.
     *
     * @contract.post cantidadTotalDeContactos() == 0
     */
    public Agenda() {
        this(new RepositorioAdapter<>(new OrdenableDecorator<>(new ArregloDinamico<Contacto>())));
    }

    /**
     * Construye una agenda inyectando un repositorio específico (Adapter).
     *
     * @param contactos el motor de almacenamiento {@link OrdenableDecorator} a utilizar.
     *
     * @contract.pre {@code contactos != null}
     * @contract.post {@code cantidadTotalDeContactos() == contactos.largo()}
     */
    public Agenda(Repositorio<Contacto> contactos) {
        this.contactos = contactos;
        this.observadores = new ArregloDinamico<>();
    }

    /**
     * Suscribe un observador a los cambios de la agenda.
     */
    public void agregarObservador(AgendaObserver observador) {
        if (observador != null) {
            this.observadores.agregar(observador);
        }
    }

    /**
     * Agrega un nuevo contacto a la agenda.
     *
     * <p>Verifica que no exista otro contacto con el mismo email antes de agregar.</p>
     *
     * @param contacto el contacto a agregar (no null).
     * @throws ContactoDuplicadoException si un contacto con este email ya existe.
     * @contract.pre contacto != null && !verificarExistenciaDeContacto(contacto.obtenerEmail())
     * @contract.post verificarExistenciaDeContacto(contacto.obtenerEmail ())
     * && cantidadTotalDeContactos() == old.cantidadTotalDeContactos() + 1
     */
    public void agregarContacto(Contacto contacto) {
        if (this.contactos.contiene(contacto)) {
            throw new ContactoDuplicadoException("El contacto ya existe en la agenda.");
        }
        this.contactos.agregar(contacto);
        this.notificarContactoAgregado(contacto);
    }

    private void notificarContactoAgregado(Contacto contacto) {
        for (AgendaObserver obs : observadores) {
            obs.contactoAgregado(contacto);
        }
    }

    /**
     * Elimina un contacto identificado por su email.
     *
     * <p>Busca linealmente el contacto con el email especificado y lo remueve
     * si existe, manteniendo la integridad de la colección.</p>
     *
     * @param email el email del contacto a eliminar.
     *
     * @return true si el contacto fue encontrado y eliminado; false en caso contrario.
     * @contract.post si retorna true: !verificarExistenciaDeContacto(email)
     * && cantidadTotalDeContactos() == old.cantidadTotalDeContactos() - 1
     */
    public boolean eliminarContacto(String email) {
        Filtrator<Contacto> criterio = Contacto.filtroPorEmail(email);
        int posicion = contactos.indiceDe(criterio);
        if (posicion != -1) {
            Contacto removido = contactos.obtener(posicion);
            contactos.remover(posicion);
            this.notificarContactoEliminado(removido);
            return true;
        }
        return false;
    }

    private void notificarContactoEliminado(Contacto contacto) {
        for (AgendaObserver obs : observadores) {
            obs.contactoEliminado(contacto);
        }
    }

    /**
     * Obtiene un contacto específico a partir de su email.
     *
     * <p>Realiza una búsqueda lineal de contactos hasta encontrar uno
     * cuyo email coincida exactamente.</p>
     *
     * @param email el email del contacto a buscar.
     *
     * @return el contacto con el email especificado, o null si no existe.
     /**
      * Busca un contacto individual por su email.
      */
     public Contacto buscarContactoPorEmail(String email) {
         Objects.requireNonNull(email);
         int posicion = contactos.indiceDe(Contacto.filtroPorEmail(email));
         if (posicion != -1) {
             return contactos.obtener(posicion);
         }
         return null;
     }

    /**
     * Realiza una búsqueda delegando en una estrategia específica.
     * Implementa el patrón Strategy.
     *
     * @param termino término de búsqueda.
     * @param estrategia la estrategia de búsqueda a aplicar.
     * @return los resultados de la búsqueda.
     */
    public Iterable<Contacto> buscar(String termino, BusquedaStrategy estrategia) {
        return buscar(estrategia.crearCriterio(termino));
    }

    /**
     * Realiza una búsqueda delegando en una estrategia específica.
     * Implementa el patrón Strategy.
     *
     * @param criterio término de búsqueda.
     * @return los resultados de la búsqueda.
     */
    public Iterable<Contacto> buscar(Filtrator<Contacto> criterio) {
        return new FiltrableDecorador<>(this.contactos).filtrar(criterio);
    }


    /**
     * Acepta la visita de un objeto para realizar operaciones externas.
     * Implementa el patrón Visitor.
     */
    public void aceptar(AgendaVisitor visitor) {
        visitor.visitarAgenda(this);
        for (Contacto c : contactos) {
            c.aceptar(visitor);
        }
    }

    /**
     * Obtiene la cantidad total de contactos almacenados en la agenda.
     *
     * @return el número de contactos (>= 0).
     */
    public int cantidadTotalDeContactos() {
        return this.contactos.largo();
    }

    /**
     * Verifica si el contacto especificado ya existe en la agenda.
     *
     * <p>La comprobación se basa en la identidad del contacto (normalmente el email).</p>
     *
     * @param contacto el contacto cuya existencia se desea verificar.
     *
     * @return {@code true} si el contacto ya está registrado en la agenda; {@code false} en caso contrario.
     * @contract.pre {@code contacto != null}
     */
    public boolean verificarExistenciaDeContacto(Contacto contacto) {
        return contactos.contiene(contacto);
    }

    /**
     * Obtiene una vista ordenada de los contactos por nombre y apellido.
     *
     * <p>Retorna una nueva secuencia con los contactos ordenados primero por
     * nombre y luego por apellido, sin modificar el repositorio original.</p>
     *
     * @return un Iterator con los contactos ordenados por nombre y apellido.
     */
    public Iterable<Contacto> listarContactosOrdenadosPorNombreApellido() {
        return contactos.ordenadoPor(
                new ComparatorCompuesto<Contacto>(
                        Contacto.ordenPorNombre(),
                        Contacto.ordenPorApellido()));
    }

    /**
     * Obtiene una vista ordenada de los contactos por apellido y nombre.
     *
     * <p>Retorna una nueva secuencia con los contactos ordenados primero por
     * apellido y luego por nombre, sin modificar el repositorio original.</p>
     *
     * @return un Iterator con los contactos ordenados por apellido y nombre.
     */
    public Iterable<Contacto> listarContactosOrdenadosPorApellidoNombre() {
        return contactos.ordenadoPor(
                new ComparatorCompuesto<Contacto>(
                        Contacto.ordenPorApellido(),
                        Contacto.ordenPorNombre()));
    }

    /**
     * Obtiene una vista ordenada de los contactos por fecha de nacimiento.
     *
     * <p>Retorna una nueva secuencia con los contactos ordenados cronológicamente
     * por fecha de nacimiento (de más antiguo a más reciente).</p>
     *
     * @return un Iterator con los contactos ordenados por fecha de nacimiento.
     */
    public Iterable<Contacto> listarContactosOrdenadosPorFechaDeNacimiento() {
        return contactos.ordenadoPor(Contacto.ordenPorFechaNacimiento());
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
        while (this.contactos.largo() > 0) {
            this.contactos.remover(0);
        }
        for (AgendaObserver obs : observadores) {
            obs.agendaLimpiada();
        }
    }

    @Override
    public Iterator<Contacto> iterator() {
        return contactos.iterator();
    }
}
