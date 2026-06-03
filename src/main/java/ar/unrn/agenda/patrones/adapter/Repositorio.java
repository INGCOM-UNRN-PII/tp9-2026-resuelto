package ar.unrn.agenda.patrones.adapter;

import ar.unrn.secuencias.interfaces.Buscable;
import ar.unrn.secuencias.interfaces.Expandable;
import ar.unrn.secuencias.interfaces.Indexable;
import ar.unrn.secuencias.interfaces.Ordenable;

/**
 * Interfaz que define el contrato de almacenamiento para la agenda,
 * desacoplándola de implementaciones concretas del motor de secuencias.
 *
 * <p>Un Repositorio es responsable de la persistencia volátil de los contactos,
 * proporcionando capacidades de acceso por índice, búsqueda y ordenamiento.</p>
 *
 * @param <T> el tipo de elementos almacenados.
 */
public interface Repositorio<T> extends
                            Indexable<T>,
                            Buscable<T>,
                            Ordenable<T>,
                            Expandable<T> {
}
